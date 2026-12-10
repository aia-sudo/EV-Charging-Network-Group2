package steps;

import ev.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;

public class ViewEVChargingLedgerSteps {

    private final CustomerManager customerManager =
            new CustomerManager();

    private final LedgerManager ledgerManager =
            new LedgerManager();

    private final PrepaidAccountManager accountManager =
            new PrepaidAccountManager(
                    customerManager, ledgerManager);

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final ChargingPointManager pointManager =
            new ChargingPointManager(stationManager);

    private final StationPriceManager priceManager =
            new StationPriceManager(stationManager);

    private final ChargingSessionManager sessionManager =
            new ChargingSessionManager(
                    pointManager,
                    priceManager,
                    accountManager,
                    stationManager);

    private String customerId = "C001";

    private final String stationId = "S001";

    private String pointId = "P001";
    private String chargingType = "AC";

    private BigDecimal energyConsumed = BigDecimal.ZERO;
    private int durationMinutes;

    private List<LedgerEntry> displayedLedger;

    private BigDecimal displayedBalance;

    private void createCustomer() {

        if (!customerManager.customerExists(customerId)) {

            customerManager.registerCustomer(
                    new Customer(
                            customerId,
                            "Anna",
                            "Bauer",
                            "anna@example.com"));

            accountManager.createAccount(customerId);
        }
    }

    private void createStation(String stationName) {

        stationManager.createStation(
                new ChargingStation(
                        stationId,
                        stationName,
                        "Vienna"));

        ChargingPoint point =
                new ChargingPoint(pointId, chargingType);

        point.setStatus("available");

        pointManager.createChargingPoint(
                stationId, point);
    }

    private void completeCharging(
            BigDecimal energyPrice,
            BigDecimal parkingPrice) {

        priceManager.updateStationPrices(
                stationId,
                energyPrice,
                energyPrice,
                parkingPrice,
                parkingPrice);

        sessionManager.startCharging(
                customerId,
                stationId,
                pointId);

        sessionManager.finishCharging(
                customerId,
                energyConsumed,
                durationMinutes);
    }

    private LedgerEntry getChargingEntry() {

        assertNotNull(displayedLedger);

        return displayedLedger.stream()
                .filter(entry ->
                        "CHARGING".equals(entry.getEntryType()))
                .findFirst()
                .orElseThrow(() ->
                        new AssertionError(
                                "Charging entry not found"));
    }

    private void assertAmount(
            BigDecimal expected,
            BigDecimal actual) {

        assertNotNull(actual);
        assertEquals(0, expected.compareTo(actual));
    }

    @Given("a ledger customer has made {int} deposits")
    public void customerHasMadeDeposits(int number) {

        createCustomer();

        for (int i = 0; i < number; i++) {

            accountManager.topUp(
                    customerId,
                    new BigDecimal("25.00"));
        }
    }

    @Given("a ledger customer has a prepaid balance of {bigdecimal}")
    public void customerHasBalance(BigDecimal balance) {

        createCustomer();

        if (balance.signum() > 0) {
            accountManager.topUp(customerId, balance);
        }
    }

    @Given("a completed charging session at station {string} with point {string} of type {string}")
    public void completedChargingSession(
            String stationName,
            String pointId,
            String chargingType) {

        this.pointId = pointId;
        this.chargingType = chargingType;

        createStation(stationName);
    }

    @Given("the session consumed {bigdecimal} kWh in {int} minutes")
    public void sessionConsumedEnergy(
            BigDecimal energy,
            int duration) {

        this.energyConsumed = energy;
        this.durationMinutes = duration;
    }

    @Given("the session energy price was {bigdecimal} and the parking price was {bigdecimal}")
    public void sessionPrices(
            BigDecimal energyPrice,
            BigDecimal parkingPrice) {

        completeCharging(energyPrice, parkingPrice);
    }

    @Given("a ledger customer has deposits and charging expenses on different dates")
    public void customerHasDifferentTransactions() {

        createCustomer();

        accountManager.topUp(
                customerId,
                new BigDecimal("100.00"),
                LocalDateTime.now().minusDays(3));

        accountManager.topUp(
                customerId,
                new BigDecimal("50.00"),
                LocalDateTime.now().minusDays(1));

        createStation("Vienna Station");

        energyConsumed = new BigDecimal("20");
        durationMinutes = 60;

        completeCharging(
                new BigDecimal("0.30"),
                new BigDecimal("0.05"));

        ledgerManager.addDeposit(
                customerId,
                new BigDecimal("0.00"),
                accountManager.getBalance(customerId),
                LocalDateTime.now().minusDays(2));
    }

    @Given("customer {string} has deposits and charging expenses in the ledger")
    public void customerHasLedgerEntries(String id) {

        this.customerId = id;

        createCustomer();

        accountManager.topUp(
                customerId,
                new BigDecimal("100.00"));

        createStation("Vienna Station");

        energyConsumed = new BigDecimal("20");
        durationMinutes = 60;

        completeCharging(
                new BigDecimal("0.30"),
                new BigDecimal("0.05"));
    }

    @Given("a ledger customer has no transactions")
    public void customerHasNoTransactions() {

        createCustomer();
    }

    @When("the customer views the EV charging ledger")
    public void customerViewsLedger() {

        displayedLedger =
                ledgerManager.getCustomerLedger(customerId);

        displayedBalance =
                accountManager.getBalance(customerId);
    }

    @When("the owner views the EV charging ledger of customer {string}")
    public void ownerViewsLedger(String id) {

        displayedLedger =
                ledgerManager.getCustomerLedger(id);

        displayedBalance =
                accountManager.getBalance(id);
    }

    @Then("{int} deposit entries should be displayed")
    public void depositEntriesShouldBeDisplayed(int number) {

        long count = displayedLedger.stream()
                .filter(entry ->
                        "DEPOSIT".equals(entry.getEntryType()))
                .count();

        assertEquals((long) number, count);
    }

    @Then("the ledger should display station {string} and charging point {string}")
    public void ledgerDisplaysStationAndPoint(
            String stationName,
            String pointId) {

        LedgerEntry entry = getChargingEntry();

        assertEquals(stationName, entry.getStationName());
        assertEquals(pointId, entry.getPointId());
    }

    @Then("the ledger should display charging type {string}")
    public void ledgerDisplaysChargingType(String type) {

        assertEquals(
                type,
                getChargingEntry().getChargingType());
    }

    @Then("the ledger should display {bigdecimal} kWh and {int} minutes")
    public void ledgerDisplaysEnergyAndDuration(
            BigDecimal energy,
            int duration) {

        LedgerEntry entry = getChargingEntry();

        assertAmount(energy, entry.getEnergyConsumed());

        assertEquals(
                duration,
                entry.getDurationMinutes());
    }

    @Then("the ledger should display energy costs of {bigdecimal}")
    public void ledgerDisplaysEnergyCost(BigDecimal cost) {

        assertAmount(
                cost,
                getChargingEntry().getEnergyCost());
    }

    @Then("the ledger should display parking costs of {bigdecimal}")
    public void ledgerDisplaysParkingCost(BigDecimal cost) {

        assertAmount(
                cost,
                getChargingEntry().getParkingCost());
    }

    @Then("the ledger should display total costs of {bigdecimal}")
    public void ledgerDisplaysTotalCost(BigDecimal cost) {

        assertAmount(
                cost,
                getChargingEntry().getTotalCost());
    }

    @Then("the ledger balance should be {bigdecimal}")
    public void ledgerBalanceShouldBe(BigDecimal balance) {

        assertAmount(balance, displayedBalance);

        if (!displayedLedger.isEmpty()) {

            LedgerEntry lastEntry = displayedLedger.get(
                    displayedLedger.size() - 1);

            assertAmount(balance, lastEntry.getBalance());
        }
    }

    @Then("the ledger entries should be sorted by date")
    public void ledgerEntriesShouldBeSorted() {

        assertTrue(displayedLedger.size() > 1);

        for (int i = 1; i < displayedLedger.size(); i++) {

            LocalDateTime previous =
                    displayedLedger.get(i - 1).getDate();

            LocalDateTime current =
                    displayedLedger.get(i).getDate();

            assertFalse(previous.isAfter(current));
        }
    }

    @Then("the owner should see the customer's deposits and charging expenses")
    public void ownerSeesTransactions() {

        assertTrue(displayedLedger.stream()
                .anyMatch(entry ->
                        "DEPOSIT".equals(entry.getEntryType())));

        assertTrue(displayedLedger.stream()
                .anyMatch(entry ->
                        "CHARGING".equals(entry.getEntryType())));

        assertTrue(displayedLedger.stream()
                .allMatch(entry ->
                        customerId.equals(entry.getCustomerId())));
    }

    @Then("the owner should see the customer's current balance")
    public void ownerSeesBalance() {

        assertAmount(
                new BigDecimal("91.00"),
                displayedBalance);
    }

    @Then("the charging ledger should be empty")
    public void ledgerShouldBeEmpty() {

        assertTrue(displayedLedger.isEmpty());
    }
}
