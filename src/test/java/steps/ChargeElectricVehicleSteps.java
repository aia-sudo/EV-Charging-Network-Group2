package steps;

import ev.Customer;
import ev.CustomerManager;
import ev.PrepaidAccountManager;
import ev.ChargingStation;
import ev.ChargingStationManager;
import ev.ChargingPoint;
import ev.ChargingPointManager;
import ev.StationPriceManager;
import ev.ChargingSession;
import ev.ChargingSessionManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class ChargeElectricVehicleSteps {

    private final CustomerManager customerManager =
            new CustomerManager();

    private final PrepaidAccountManager accountManager =
            new PrepaidAccountManager(customerManager);

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final ChargingPointManager pointManager =
            new ChargingPointManager(stationManager);

    private final StationPriceManager priceManager =
            new StationPriceManager(stationManager);

    private final ChargingSessionManager sessionManager =
            new ChargingSessionManager(
                    pointManager, priceManager, accountManager);

    private final String customerId = "C001";
    private final String stationId = "S001";
    private final String pointId = "P001";

    private ChargingPoint chargingPoint;
    private ChargingSession completedSession;

    private boolean chargingRejected;

    @Given("a charging customer has a prepaid balance of {bigdecimal}")
    public void customerHasBalance(BigDecimal balance) {

        customerManager.registerCustomer(
                new Customer(customerId,
                        "Anna", "Bauer", "anna@example.com"));

        accountManager.createAccount(customerId);

        if (balance.signum() > 0) {
            accountManager.topUp(customerId, balance);
        }
    }

    private void createChargingPoint(
            String type, String status) {

        stationManager.createStation(
                new ChargingStation(stationId,
                        "Test Station", "Vienna"));

        chargingPoint = new ChargingPoint(pointId, type);

        chargingPoint.setStatus(status);

        pointManager.createChargingPoint(
                stationId, chargingPoint);

        priceManager.updateStationPrices(
                stationId,
                new BigDecimal("0.30"),
                new BigDecimal("0.50"),
                new BigDecimal("0.05"),
                new BigDecimal("0.10"));
    }

    @Given("a charging point of type {string} is available for charging")
    public void chargingPointIsAvailable(String type) {

        createChargingPoint(type, "available");
    }

    @Given("the selected charging point has status {string}")
    public void chargingPointHasStatus(String status) {

        createChargingPoint("AC", status);
    }

    @Given("the charging energy price is {bigdecimal} and the parking price is {bigdecimal}")
    public void chargingPricesAre(
            BigDecimal energyPrice,
            BigDecimal parkingPrice) {

        priceManager.updateStationPrices(
                stationId,
                energyPrice,
                energyPrice,
                parkingPrice,
                parkingPrice);
    }

    @When("the customer charges {bigdecimal} kWh for {int} minutes")
    public void customerChargesVehicle(
            BigDecimal energy, int duration) {

        sessionManager.startCharging(
                customerId, stationId, pointId);

        completedSession =
                sessionManager.finishCharging(
                        customerId, energy, duration);
    }

    @When("the customer attempts to start charging")
    public void customerAttemptsCharging() {

        try {

            sessionManager.startCharging(
                    customerId, stationId, pointId);

            chargingRejected = false;

        } catch (IllegalArgumentException e) {

            chargingRejected = true;
        }
    }

    @When("the customer starts charging")
    public void customerStartsCharging() {

        sessionManager.startCharging(
                customerId, stationId, pointId);
    }

    @When("the charging prices change to {bigdecimal} and {bigdecimal}")
    public void chargingPricesChange(
            BigDecimal energyPrice,
            BigDecimal parkingPrice) {

        priceManager.updateStationPrices(
                stationId,
                energyPrice,
                energyPrice,
                parkingPrice,
                parkingPrice);
    }

    @When("the customer finishes charging after {bigdecimal} kWh and {int} minutes")
    public void customerFinishesCharging(
            BigDecimal energy, int duration) {

        completedSession =
                sessionManager.finishCharging(
                        customerId, energy, duration);
    }

    @Then("the total charging cost should be {bigdecimal}")
    public void totalChargingCostShouldBe(
            BigDecimal expectedCost) {

        assertNotNull(completedSession);

        assertEquals(0, expectedCost.compareTo(
                completedSession.getTotalCost()));
    }

    @Then("the remaining prepaid balance should be {bigdecimal}")
    public void remainingBalanceShouldBe(
            BigDecimal expectedBalance) {

        assertEquals(0, expectedBalance.compareTo(
                accountManager.getBalance(customerId)));
    }

    @Then("the charging point should be available again")
    public void chargingPointShouldBeAvailable() {

        assertEquals("available",
                pointManager.getChargingPoint(pointId)
                        .getStatus());
    }

    @Then("the charging request should be rejected")
    public void chargingRequestShouldBeRejected() {

        assertTrue(chargingRejected);

        assertNull(sessionManager.getActiveSession(
                customerId));
    }

    @Then("the selected charging point should be occupied")
    public void chargingPointShouldBeOccupied() {

        assertEquals("occupied",
                pointManager.getChargingPoint(pointId)
                        .getStatus());
    }
}

