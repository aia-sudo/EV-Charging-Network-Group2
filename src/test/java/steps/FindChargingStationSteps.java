package steps;

import ev.ChargingStation;
import ev.ChargingStationManager;
import ev.ChargingPoint;
import ev.ChargingPointManager;
import ev.StationPrice;
import ev.StationPriceManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.*;

public class FindChargingStationSteps {

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final ChargingPointManager pointManager =
            new ChargingPointManager(stationManager);

    private final StationPriceManager priceManager =
            new StationPriceManager(stationManager);

    private int displayedStationCount;
    private List<ChargingPoint> displayedPoints;
    private StationPrice displayedPrices;

    @Given("the charging network contains {int} charging stations")
    public void networkContainsStations(int number) {

        for (int i = 1; i <= number; i++) {

            String stationId = String.format("S%03d", i);

            stationManager.createStation(
                    new ChargingStation(stationId,
                            "Station " + i, "Vienna"));
        }
    }

    @When("the customer views all charging stations")
    public void customerViewsAllStations() {

        displayedStationCount =
                stationManager.getAllStations().size();
    }

    @Then("{int} charging stations should be displayed to the customer")
    public void stationsShouldBeDisplayed(int number) {

        assertEquals(number, displayedStationCount);
    }

    @Given("station {string} has a charging point {string} of type {string} with status {string}")
    public void stationHasChargingPoint(
            String stationId, String pointId,
            String type, String status) {

        stationManager.createStation(
                new ChargingStation(stationId,
                        "Test Station", "Vienna"));

        ChargingPoint point =
                new ChargingPoint(pointId, type);

        point.setStatus(status);

        pointManager.createChargingPoint(stationId, point);
    }

    @When("the customer views charging points at station {string}")
    public void customerViewsChargingPoints(String stationId) {

        displayedPoints =
                pointManager.getChargingPoints(stationId);
    }

    @Then("charging point {string} should have type {string} and status {string}")
    public void chargingPointShouldHaveTypeAndStatus(
            String pointId, String type, String status) {

        ChargingPoint point = displayedPoints.stream()
                .filter(p -> p.getPointId().equals(pointId))
                .findFirst()
                .orElse(null);

        assertNotNull(point);
        assertEquals(type, point.getType());
        assertEquals(status, point.getStatus());
    }

    @Given("station {string} has customer energy prices {bigdecimal} and {bigdecimal} and parking prices {bigdecimal} and {bigdecimal}")
    public void stationHasPrices(
            String stationId,
            BigDecimal acEnergy,
            BigDecimal dcEnergy,
            BigDecimal acParking,
            BigDecimal dcParking) {

        stationManager.createStation(
                new ChargingStation(stationId,
                        "Test Station", "Vienna"));

        priceManager.updateStationPrices(
                stationId, acEnergy, dcEnergy,
                acParking, dcParking);
    }

    @When("the customer views prices at station {string}")
    public void customerViewsPrices(String stationId) {

        displayedPrices =
                priceManager.getStationPrice(stationId);
    }

    @Then("the customer displayed energy prices should be {bigdecimal} and {bigdecimal}")
    public void displayedEnergyPricesShouldBe(
            BigDecimal acEnergy, BigDecimal dcEnergy) {

        assertNotNull(displayedPrices);

        assertEquals(0, acEnergy.compareTo(
                displayedPrices.getAcEnergyPrice()));

        assertEquals(0, dcEnergy.compareTo(
                displayedPrices.getDcEnergyPrice()));
    }

    @Then("the customer displayed parking prices should be {bigdecimal} and {bigdecimal}")
    public void displayedParkingPricesShouldBe(
            BigDecimal acParking, BigDecimal dcParking) {

        assertNotNull(displayedPrices);

        assertEquals(0, acParking.compareTo(
                displayedPrices.getAcParkingPrice()));

        assertEquals(0, dcParking.compareTo(
                displayedPrices.getDcParkingPrice()));
    }
}
