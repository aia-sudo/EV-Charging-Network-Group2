package steps;

import ev.ChargingStation;
import ev.ChargingStationManager;
import ev.StationPrice;
import ev.StationPriceManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class StationPriceSteps {

    private final ChargingStationManager stationManager =
            new ChargingStationManager();

    private final StationPriceManager priceManager =
            new StationPriceManager(stationManager);

    private StationPrice displayedPrices;

    @Given("a charging station with ID {string} exists for station prices")
    public void stationExists(String stationId) {

        stationManager.createStation(
                new ChargingStation(
                        stationId, "Test Station", "Vienna"));
    }

    @When("the owner sets the {string} energy price to {bigdecimal} at station {string}")
    public void setEnergyPrice(
            String type, BigDecimal price, String stationId) {

        StationPrice prices =
                priceManager.getStationPrice(stationId);

        if ("AC".equals(type)) {
            priceManager.setEnergyPrices(
                    stationId, price, prices.getDcEnergyPrice());
        } else if ("DC".equals(type)) {
            priceManager.setEnergyPrices(
                    stationId, prices.getAcEnergyPrice(), price);
        } else {
            throw new IllegalArgumentException("Invalid charging type");
        }
    }

    @Then("the {string} energy price at station {string} should be {bigdecimal}")
    public void energyPriceShouldBe(
            String type, String stationId, BigDecimal expected) {

        StationPrice prices =
                priceManager.getStationPrice(stationId);

        BigDecimal actual = "AC".equals(type)
                ? prices.getAcEnergyPrice()
                : prices.getDcEnergyPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @When("the owner sets the {string} parking price to {bigdecimal} at station {string}")
    public void setParkingPrice(
            String type, BigDecimal price, String stationId) {

        StationPrice prices =
                priceManager.getStationPrice(stationId);

        if ("AC".equals(type)) {
            priceManager.setParkingPrices(
                    stationId, price, prices.getDcParkingPrice());
        } else if ("DC".equals(type)) {
            priceManager.setParkingPrices(
                    stationId, prices.getAcParkingPrice(), price);
        } else {
            throw new IllegalArgumentException("Invalid charging type");
        }
    }

    @Then("the {string} parking price at station {string} should be {bigdecimal}")
    public void parkingPriceShouldBe(
            String type, String stationId, BigDecimal expected) {

        StationPrice prices =
                priceManager.getStationPrice(stationId);

        BigDecimal actual = "AC".equals(type)
                ? prices.getAcParkingPrice()
                : prices.getDcParkingPrice();

        assertEquals(0, expected.compareTo(actual));
    }

    @Given("station {string} has energy prices {bigdecimal} and {bigdecimal} and parking prices {bigdecimal} and {bigdecimal}")
    public void stationHasPrices(
            String stationId,
            BigDecimal acEnergy,
            BigDecimal dcEnergy,
            BigDecimal acParking,
            BigDecimal dcParking) {

        stationExists(stationId);

        priceManager.updateStationPrices(
                stationId,
                acEnergy,
                dcEnergy,
                acParking,
                dcParking);
    }

    @When("the owner views prices at station {string}")
    public void viewStationPrices(String stationId) {

        displayedPrices =
                priceManager.getStationPrice(stationId);
    }

    @Then("the displayed energy prices should be {bigdecimal} and {bigdecimal}")
    public void displayedEnergyPricesShouldBe(
            BigDecimal acEnergy, BigDecimal dcEnergy) {

        assertNotNull(displayedPrices);

        assertEquals(0, acEnergy.compareTo(
                displayedPrices.getAcEnergyPrice()));

        assertEquals(0, dcEnergy.compareTo(
                displayedPrices.getDcEnergyPrice()));
    }

    @Then("the displayed parking prices should be {bigdecimal} and {bigdecimal}")
    public void displayedParkingPricesShouldBe(
            BigDecimal acParking, BigDecimal dcParking) {

        assertNotNull(displayedPrices);

        assertEquals(0, acParking.compareTo(
                displayedPrices.getAcParkingPrice()));

        assertEquals(0, dcParking.compareTo(
                displayedPrices.getDcParkingPrice()));
    }

    @Given("the {string} energy price at station {string} is {bigdecimal}")
    public void existingEnergyPrice(
            String type, String stationId, BigDecimal price) {

        setEnergyPrice(type, price, stationId);
    }
}

