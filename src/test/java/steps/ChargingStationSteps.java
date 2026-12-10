package steps;

import ev.ChargingStation;
import ev.ChargingStationManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class ChargingStationSteps {

    private final ChargingStationManager manager =
            new ChargingStationManager();

    private boolean creationRejected;
    private List<ChargingStation> displayedStations;

    @Given("no charging station with ID {string} exists")
    public void noStationExists(String stationId) {
        assertNull(manager.getStation(stationId));
    }

    @When("the owner creates a charging station with ID {string}, name {string} and location {string}")
    public void createStation(String stationId,
                              String name,
                              String location) {

        manager.createStation(
                new ChargingStation(stationId, name, location)
        );
    }

    @Then("the charging station {string} should exist")
    public void stationShouldExist(String stationId) {
        assertNotNull(manager.getStation(stationId));
    }

    @Given("a charging station with ID {string} already exists")
    public void stationAlreadyExists(String stationId) {
        manager.createStation(
                new ChargingStation(stationId,
                        "Vienna Station", "Vienna")
        );
    }

    @When("the owner attempts to create another charging station with ID {string}")
    public void createDuplicateStation(String stationId) {
        try {
            manager.createStation(
                    new ChargingStation(stationId,
                            "Duplicate Station", "Vienna")
            );
            creationRejected = false;

        } catch (IllegalArgumentException e) {
            creationRejected = true;
        }
    }

    @Then("the creation should be rejected")
    public void creationShouldBeRejected() {
        assertTrue(creationRejected);
    }

    @Given("the following charging stations exist:")
    public void followingStationsExist(DataTable table) {

        for (Map<String, String> row :
                table.asMaps(String.class, String.class)) {

            manager.createStation(
                    new ChargingStation(
                            row.get("stationId"),
                            row.get("name"),
                            row.get("location")
                    )
            );
        }
    }

    @When("the owner views all charging stations")
    public void viewAllStations() {
        displayedStations = manager.getAllStations();
    }

    @Then("{int} charging stations should be displayed")
    public void stationsShouldBeDisplayed(int number) {
        assertEquals(number, displayedStations.size());
    }

    @Given("no charging stations exist")
    public void noChargingStationsExist() {
        assertTrue(manager.getAllStations().isEmpty());
    }
}