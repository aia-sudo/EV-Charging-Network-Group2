package ev;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LedgerEntry {

    private final String customerId;
    private final LocalDateTime date;
    private final String entryType;

    private final String stationName;
    private final String pointId;
    private final String chargingType;

    private final BigDecimal energyConsumed;
    private final int durationMinutes;

    private final BigDecimal depositAmount;
    private final BigDecimal energyCost;
    private final BigDecimal parkingCost;
    private final BigDecimal totalCost;
    private final BigDecimal balance;

    public LedgerEntry(
            String customerId,
            LocalDateTime date,
            String entryType,
            String stationName,
            String pointId,
            String chargingType,
            BigDecimal energyConsumed,
            int durationMinutes,
            BigDecimal depositAmount,
            BigDecimal energyCost,
            BigDecimal parkingCost,
            BigDecimal totalCost,
            BigDecimal balance) {

        this.customerId = customerId;
        this.date = date;
        this.entryType = entryType;
        this.stationName = stationName;
        this.pointId = pointId;
        this.chargingType = chargingType;
        this.energyConsumed = energyConsumed;
        this.durationMinutes = durationMinutes;
        this.depositAmount = depositAmount;
        this.energyCost = energyCost;
        this.parkingCost = parkingCost;
        this.totalCost = totalCost;
        this.balance = balance;
    }

    public String getCustomerId() {
        return customerId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getEntryType() {
        return entryType;
    }

    public String getStationName() {
        return stationName;
    }

    public String getPointId() {
        return pointId;
    }

    public String getChargingType() {
        return chargingType;
    }

    public BigDecimal getEnergyConsumed() {
        return energyConsumed;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BigDecimal getDepositAmount() {
        return depositAmount;
    }

    public BigDecimal getEnergyCost() {
        return energyCost;
    }

    public BigDecimal getParkingCost() {
        return parkingCost;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}

