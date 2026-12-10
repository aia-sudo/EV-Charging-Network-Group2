package ev;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public class ChargingSession {

    private final String customerId;
    private final String stationId;
    private final String pointId;
    private final String chargingType;

    private final BigDecimal energyPrice;
    private final BigDecimal parkingPrice;

    private final LocalDateTime startTime;
    private LocalDateTime endTime;

    private BigDecimal energyConsumed = BigDecimal.ZERO;
    private int durationMinutes;

    private BigDecimal totalCost = new BigDecimal("0.00");

    private boolean completed;

    public ChargingSession(
            String customerId,
            String stationId,
            String pointId,
            String chargingType,
            BigDecimal energyPrice,
            BigDecimal parkingPrice) {

        this.customerId = customerId;
        this.stationId = stationId;
        this.pointId = pointId;
        this.chargingType = chargingType;
        this.energyPrice = energyPrice;
        this.parkingPrice = parkingPrice;

        this.startTime = LocalDateTime.now();
    }

    public BigDecimal calculateCost(
            BigDecimal energy,
            int duration) {

        if (energy == null ||
                energy.signum() < 0 ||
                duration < 0) {

            throw new IllegalArgumentException(
                    "Invalid charging data");
        }

        BigDecimal energyCost =
                energy.multiply(energyPrice);

        BigDecimal parkingCost =
                parkingPrice.multiply(
                        BigDecimal.valueOf(duration));

        return energyCost.add(parkingCost)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public void finishCharging(
            BigDecimal energy,
            int duration) {

        if (completed) {
            throw new IllegalArgumentException(
                    "Charging session already completed");
        }

        this.totalCost = calculateCost(energy, duration);
        this.energyConsumed = energy;
        this.durationMinutes = duration;
        this.endTime = LocalDateTime.now();
        this.completed = true;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getStationId() {
        return stationId;
    }

    public String getPointId() {
        return pointId;
    }

    public String getChargingType() {
        return chargingType;
    }

    public BigDecimal getEnergyPrice() {
        return energyPrice;
    }

    public BigDecimal getParkingPrice() {
        return parkingPrice;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public BigDecimal getEnergyConsumed() {
        return energyConsumed;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BigDecimal getEnergyCost() {
        return energyConsumed.multiply(energyPrice);
    }

    public BigDecimal getParkingCost() {
        return parkingPrice.multiply(
                BigDecimal.valueOf(durationMinutes));
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public boolean isCompleted() {
        return completed;
    }
}
