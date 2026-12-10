package ev;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChargingSessionManager {

    private final ChargingPointManager pointManager;
    private final StationPriceManager priceManager;
    private final PrepaidAccountManager accountManager;
    private final ChargingStationManager stationManager;
    private final LedgerManager ledgerManager;

    private final Map<String, ChargingSession> activeSessions =
            new HashMap<>();

    private final List<ChargingSession> completedSessions =
            new ArrayList<>();

    public ChargingSessionManager(
            ChargingPointManager pointManager,
            StationPriceManager priceManager,
            PrepaidAccountManager accountManager) {

        this(pointManager, priceManager, accountManager, null);
    }

    public ChargingSessionManager(
            ChargingPointManager pointManager,
            StationPriceManager priceManager,
            PrepaidAccountManager accountManager,
            ChargingStationManager stationManager) {

        this.pointManager = pointManager;
        this.priceManager = priceManager;
        this.accountManager = accountManager;
        this.stationManager = stationManager;
        this.ledgerManager = accountManager.getLedgerManager();
    }

    public ChargingSession startCharging(
            String customerId,
            String stationId,
            String pointId) {

        if (!accountManager.hasAccount(customerId)) {
            throw new IllegalArgumentException(
                    "Prepaid account does not exist");
        }

        if (accountManager.getBalance(customerId).signum() <= 0) {
            throw new IllegalArgumentException(
                    "Insufficient prepaid balance");
        }

        if (activeSessions.containsKey(customerId)) {
            throw new IllegalArgumentException(
                    "Customer already has an active session");
        }

        ChargingPoint point = pointManager
                .getChargingPoints(stationId)
                .stream()
                .filter(p -> p.getPointId().equals(pointId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Charging point does not exist"));

        if (!"available".equals(point.getStatus())) {
            throw new IllegalArgumentException(
                    "Charging point is not available");
        }

        StationPrice prices =
                priceManager.getStationPrice(stationId);

        BigDecimal energyPrice;
        BigDecimal parkingPrice;

        if ("AC".equalsIgnoreCase(point.getType())) {

            energyPrice = prices.getAcEnergyPrice();
            parkingPrice = prices.getAcParkingPrice();

        } else if ("DC".equalsIgnoreCase(point.getType())) {

            energyPrice = prices.getDcEnergyPrice();
            parkingPrice = prices.getDcParkingPrice();

        } else {

            throw new IllegalArgumentException(
                    "Invalid charging type");
        }

        ChargingSession session = new ChargingSession(
                customerId,
                stationId,
                pointId,
                point.getType(),
                energyPrice,
                parkingPrice);

        pointManager.updateChargingPointStatus(
                pointId, "occupied");

        activeSessions.put(customerId, session);

        return session;
    }

    public ChargingSession finishCharging(
            String customerId,
            BigDecimal energy,
            int duration) {

        ChargingSession session =
                activeSessions.get(customerId);

        if (session == null) {
            throw new IllegalArgumentException(
                    "No active charging session");
        }

        String stationName = session.getStationId();

        if (stationManager != null) {

            ChargingStation station =
                    stationManager.getStation(
                            session.getStationId());

            if (station != null) {
                stationName = station.getName();
            }
        }

        BigDecimal totalCost =
                session.calculateCost(energy, duration);

        accountManager.deductBalance(
                customerId, totalCost);

        session.finishCharging(energy, duration);

        pointManager.updateChargingPointStatus(
                session.getPointId(), "available");

        activeSessions.remove(customerId);

        completedSessions.add(session);

        ledgerManager.addChargingSession(
                session,
                stationName,
                accountManager.getBalance(customerId));

        return session;
    }

    public ChargingSession getActiveSession(
            String customerId) {

        return activeSessions.get(customerId);
    }

    public List<ChargingSession> getCompletedSessions() {

        return new ArrayList<>(completedSessions);
    }

    public List<ChargingSession> getCustomerSessions(
            String customerId) {

        List<ChargingSession> sessions =
                new ArrayList<>();

        for (ChargingSession session : completedSessions) {

            if (session.getCustomerId().equals(customerId)) {
                sessions.add(session);
            }
        }

        return sessions;
    }
}
