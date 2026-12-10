package ev;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrepaidAccountManager {

    private final CustomerManager customerManager;

    private final LedgerManager ledgerManager;

    private final Map<String, PrepaidAccount> accounts =
            new HashMap<>();

    public PrepaidAccountManager(
            CustomerManager customerManager) {

        this(customerManager, new LedgerManager());
    }

    public PrepaidAccountManager(
            CustomerManager customerManager,
            LedgerManager ledgerManager) {

        this.customerManager = customerManager;
        this.ledgerManager = ledgerManager;
    }

    public void createAccount(String customerId) {

        if (!customerManager.customerExists(customerId)) {
            throw new IllegalArgumentException(
                    "Customer does not exist");
        }

        if (accounts.containsKey(customerId)) {
            throw new IllegalArgumentException(
                    "Prepaid account already exists");
        }

        accounts.put(
                customerId,
                new PrepaidAccount(customerId));
    }

    public PrepaidAccount getAccount(String customerId) {
        return accounts.get(customerId);
    }

    public boolean hasAccount(String customerId) {
        return accounts.containsKey(customerId);
    }

    public BigDecimal getBalance(String customerId) {
        return requireAccount(customerId).getBalance();
    }

    public void topUp(
            String customerId,
            BigDecimal amount) {

        topUp(customerId, amount, LocalDateTime.now());
    }

    public void topUp(
            String customerId,
            BigDecimal amount,
            LocalDateTime date) {

        if (date == null) {
            throw new IllegalArgumentException(
                    "Transaction date is required");
        }

        PrepaidAccount account =
                requireAccount(customerId);

        account.topUp(amount);

        ledgerManager.addDeposit(
                customerId,
                amount,
                account.getBalance(),
                date);
    }

    public void deductBalance(
            String customerId,
            BigDecimal amount) {

        requireAccount(customerId).deductBalance(amount);
    }

    public List<BigDecimal> getTopUpHistory(
            String customerId) {

        return requireAccount(customerId)
                .getTopUpHistory();
    }

    public LedgerManager getLedgerManager() {
        return ledgerManager;
    }

    private PrepaidAccount requireAccount(
            String customerId) {

        PrepaidAccount account = accounts.get(customerId);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Prepaid account does not exist");
        }

        return account;
    }
}
