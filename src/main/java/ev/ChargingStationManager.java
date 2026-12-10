package ev;

import java.util.ArrayList;
import java.util.List;

public class ChargingStationManager {

    private final List<ChargingStation> chargingStations =
            new ArrayList<>();

    public void createStation(ChargingStation station) {

        if (getStation(station.getStationId()) != null) {
            throw new IllegalArgumentException(
                    "Charging station already exists");
        }

        chargingStations.add(station);
    }

    public ChargingStation getStation(String stationId) {

        for (ChargingStation station : chargingStations) {

            if (station.getStationId().equals(stationId)) {
                return station;
            }
        }

        return null;
    }

    public List<ChargingStation> getAllStations() {
        return new ArrayList<>(chargingStations);
    }
}
