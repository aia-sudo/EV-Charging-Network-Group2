package ev;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class StationPriceManager {

    private final ChargingStationManager stationManager;

    private final Map<String, StationPrice> stationPrices =
            new HashMap<>();

    public StationPriceManager(
            ChargingStationManager stationManager) {

        this.stationManager = stationManager;
    }

    public StationPrice getStationPrice(String stationId) {

        if (stationManager.getStation(stationId) == null) {
            throw new IllegalArgumentException(
                    "Charging station does not exist");
        }

        return stationPrices.computeIfAbsent(
                stationId, StationPrice::new);
    }

    public void setEnergyPrices(
            String stationId,
            BigDecimal acPrice,
            BigDecimal dcPrice) {

        validatePrice(acPrice);
        validatePrice(dcPrice);

        StationPrice prices = getStationPrice(stationId);

        prices.setAcEnergyPrice(acPrice);
        prices.setDcEnergyPrice(dcPrice);
    }

    public void setParkingPrices(
            String stationId,
            BigDecimal acPrice,
            BigDecimal dcPrice) {

        validatePrice(acPrice);
        validatePrice(dcPrice);

        StationPrice prices = getStationPrice(stationId);

        prices.setAcParkingPrice(acPrice);
        prices.setDcParkingPrice(dcPrice);
    }

    public void updateStationPrices(
            String stationId,
            BigDecimal acEnergyPrice,
            BigDecimal dcEnergyPrice,
            BigDecimal acParkingPrice,
            BigDecimal dcParkingPrice) {

        validatePrice(acEnergyPrice);
        validatePrice(dcEnergyPrice);
        validatePrice(acParkingPrice);
        validatePrice(dcParkingPrice);

        setEnergyPrices(
                stationId, acEnergyPrice, dcEnergyPrice);

        setParkingPrices(
                stationId, acParkingPrice, dcParkingPrice);
    }

    private void validatePrice(BigDecimal price) {

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Price must not be negative or null");
        }
    }
}
