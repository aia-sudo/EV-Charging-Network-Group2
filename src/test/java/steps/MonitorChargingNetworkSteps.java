package steps;

import ev.ChargingStation;
import ev.ChargingStationManager;
import ev.ChargingPoint;
import ev.ChargingPointManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.Assert.*;

public class MonitorChargingNetworkSteps {

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final ChargingPointManager pointManager =
            new ChargingPointManager(stationManager);

    private String displayedStationStatus;
    private String displayedPointStatus;

    @Given("station {string} has {int} available and {int} unavailable charging points")
    public void stationHasChargingPoints(
            String stationId, int available, int unavailable) {

        stationManager.createStation(
                new ChargingStation(
                        stationId, "Test Station", "Vienna"));

        for (int i = 1; i <= available + unavailable; i++) {

            ChargingPoint point =
                    new ChargingPoint("P" + i, "AC");

            if (i <= available) {
                point.setStatus("available");
            } else {
                point.setStatus("occupied");
            }

            pointManager.createChargingPoint(stationId, point);
        }
    }

    @When("the owner views the status of station {string}")
    public void viewStationStatus(String stationId) {

        boolean available = pointManager
                .getChargingPoints(stationId)
                .stream()
                .anyMatch(point ->
                        "available".equals(point.getStatus()));

        displayedStationStatus =
                available ? "available" : "unavailable";
    }

    @Then("the station status should be {string}")
    public void stationStatusShouldBe(String status) {

        assertEquals(status, displayedStationStatus);
    }

    @Given("charging point {string} has status {string}")
    public void chargingPointHasStatus(
            String pointId, String status) {

        stationManager.createStation(
                new ChargingStation(
                        "S001", "Test Station", "Vienna"));

        ChargingPoint point =
                new ChargingPoint(pointId, "AC");

        point.setStatus(status);

        pointManager.createChargingPoint("S001", point);
    }

    @When("the owner checks the availability of charging point {string}")
    public void checkChargingPointAvailability(String pointId) {

        ChargingPoint point =
                pointManager.getChargingPoint(pointId);

        assertNotNull(point);

        displayedPointStatus = point.getStatus();
    }

    @Then("the displayed charging point status should be {string}")
    public void displayedChargingPointStatusShouldBe(String status) {

        assertEquals(status, displayedPointStatus);
    }
}

