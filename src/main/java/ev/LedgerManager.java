package ev;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LedgerManager {

    private final List<LedgerEntry> entries =
            new ArrayList<>();

    public void addDeposit(
            String customerId,
            BigDecimal amount,
            BigDecimal balance,
            LocalDateTime date) {

        LedgerEntry entry = new LedgerEntry(
                customerId,
                date,
                "DEPOSIT",
                null,
                null,
                null,
                BigDecimal.ZERO,
                0,
                amount,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                balance);

        entries.add(entry);
    }

    public void addChargingSession(
            ChargingSession session,
            String stationName,
            BigDecimal balance) {

        if (!session.isCompleted()) {
            throw new IllegalArgumentException(
                    "Charging session is not completed");
        }

        BigDecimal energyCost =
                session.getEnergyConsumed()
                        .multiply(session.getEnergyPrice());

        BigDecimal parkingCost =
                session.getParkingPrice().multiply(
                        BigDecimal.valueOf(
                                session.getDurationMinutes()));

        LedgerEntry entry = new LedgerEntry(
                session.getCustomerId(),
                session.getEndTime(),
                "CHARGING",
                stationName,
                session.getPointId(),
                session.getChargingType(),
                session.getEnergyConsumed(),
                session.getDurationMinutes(),
                BigDecimal.ZERO,
                energyCost,
                parkingCost,
                session.getTotalCost(),
                balance);

        entries.add(entry);
    }

    public List<LedgerEntry> getCustomerLedger(
            String customerId) {

        List<LedgerEntry> customerEntries =
                new ArrayList<>();

        for (LedgerEntry entry : entries) {

            if (entry.getCustomerId().equals(customerId)) {
                customerEntries.add(entry);
            }
        }

        customerEntries.sort(
                Comparator.comparing(LedgerEntry::getDate));

        return customerEntries;
    }

    public List<LedgerEntry> getAllEntries() {

        List<LedgerEntry> sortedEntries =
                new ArrayList<>(entries);

        sortedEntries.sort(
                Comparator.comparing(LedgerEntry::getDate));

        return sortedEntries;
    }

    public List<LedgerEntry> getDepositEntries(
            String customerId) {

        List<LedgerEntry> deposits = new ArrayList<>();

        for (LedgerEntry entry :
                getCustomerLedger(customerId)) {

            if ("DEPOSIT".equals(entry.getEntryType())) {
                deposits.add(entry);
            }
        }

        return deposits;
    }

    public List<LedgerEntry> getChargingEntries(
            String customerId) {

        List<LedgerEntry> chargingEntries =
                new ArrayList<>();

        for (LedgerEntry entry :
                getCustomerLedger(customerId)) {

            if ("CHARGING".equals(entry.getEntryType())) {
                chargingEntries.add(entry);
            }
        }

        return chargingEntries;
    }
}
