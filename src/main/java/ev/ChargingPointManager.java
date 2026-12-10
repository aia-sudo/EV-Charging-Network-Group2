package ev;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChargingPointManager {

    private final ChargingStationManager stationManager;

    private final Map<String, List<ChargingPoint>> chargingPoints =
            new HashMap<>();

    public ChargingPointManager(ChargingStationManager stationManager) {
        this.stationManager = stationManager;
    }

    public void createChargingPoint(String stationId, ChargingPoint point) {

        if (stationManager.getStation(stationId) == null) {
            throw new IllegalArgumentException(
                    "Charging station does not exist");
        }

        if (getChargingPoint(point.getPointId()) != null) {
            throw new IllegalArgumentException(
                    "Charging point already exists");
        }

        List<ChargingPoint> points = chargingPoints.computeIfAbsent(
                stationId, id -> new ArrayList<>());

        if (points.size() >= 5) {
            throw new IllegalArgumentException(
                    "Maximum number of charging points reached");
        }

        points.add(point);
    }

    public List<ChargingPoint> getChargingPoints(String stationId) {

        return new ArrayList<>(
                chargingPoints.getOrDefault(stationId, List.of()));
    }

    public ChargingPoint getChargingPoint(String pointId) {

        for (List<ChargingPoint> points : chargingPoints.values()) {

            for (ChargingPoint point : points) {

                if (point.getPointId().equals(pointId)) {
                    return point;
                }
            }
        }

        return null;
    }

    public void updateChargingPointStatus(String pointId, String status) {

        ChargingPoint point = getChargingPoint(pointId);

        if (point == null) {
            throw new IllegalArgumentException(
                    "Charging point does not exist");
        }

        point.setStatus(status);
    }
}