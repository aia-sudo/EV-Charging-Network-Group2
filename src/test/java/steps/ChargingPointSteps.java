package steps;

import ev.ChargingStation;
import ev.ChargingStationManager;
import ev.ChargingPoint;
import ev.ChargingPointManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.List;

import static org.junit.Assert.*;

public class ChargingPointSteps {

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final ChargingPointManager pointManager =
            new ChargingPointManager(stationManager);

    private List<ChargingPoint> displayedPoints;

    private String selectedPointId;

    @Given("a charging station with ID {string} exists for charging points")
    public void stationExists(String stationId) {

        stationManager.createStation(
                new ChargingStation(
                        stationId, "Test Station", "Vienna"));
    }

    @When("the owner creates a charging point {string} of type {string} at station {string}")
    public void createChargingPoint(
            String pointId, String type, String stationId) {

        ChargingPoint point =
                new ChargingPoint(pointId, type);

        pointManager.createChargingPoint(stationId, point);
    }

    @Then("charging point {string} should exist at station {string}")
    public void chargingPointShouldExist(
            String pointId, String stationId) {

        assertTrue(
                pointManager.getChargingPoints(stationId)
                        .stream()
                        .anyMatch(point ->
                                point.getPointId().equals(pointId)));
    }

    @Given("a charging station {string} with {int} charging points exists")
    public void stationWithChargingPointsExists(
            String stationId, int number) {

        stationExists(stationId);

        for (int i = 1; i <= number; i++) {

            String pointId = "P" + i;

            ChargingPoint point =
                    new ChargingPoint(pointId, "AC");

            pointManager.createChargingPoint(
                    stationId, point);
        }
    }

    @When("the owner views charging points at station {string}")
    public void viewChargingPoints(String stationId) {

        displayedPoints =
                pointManager.getChargingPoints(stationId);
    }

    @Then("{int} charging points should be displayed")
    public void chargingPointsShouldBeDisplayed(int number) {

        assertEquals(number, displayedPoints.size());
    }

    @Given("charging point {string} exists")
    public void chargingPointExists(String pointId) {

        stationExists("S001");

        pointManager.createChargingPoint(
                "S001",
                new ChargingPoint(pointId, "AC"));

        selectedPointId = pointId;
    }

    @When("the owner changes its status to {string}")
    public void changeChargingPointStatus(String status) {

        pointManager.updateChargingPointStatus(
                selectedPointId, status);
    }

    @Then("charging point {string} should have status {string}")
    public void chargingPointShouldHaveStatus(
            String pointId, String status) {

        ChargingPoint point =
                pointManager.getChargingPoint(pointId);

        assertNotNull(point);

        assertEquals(status, point.getStatus());
    }
}
