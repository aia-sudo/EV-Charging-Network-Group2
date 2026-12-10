package ev;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PrepaidAccount {

    private final String customerId;

    private BigDecimal balance =
            new BigDecimal("0.00");

    private final List<BigDecimal> topUpHistory =
            new ArrayList<>();

    public PrepaidAccount(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void topUp(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Top-up amount must be positive");
        }

        balance = balance.add(amount);

        topUpHistory.add(amount);
    }

    public List<BigDecimal> getTopUpHistory() {
        return new ArrayList<>(topUpHistory);
    }

    public void deductBalance(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Invalid deduction amount");
        }

        if (balance.compareTo(amount) < 0) {

            throw new IllegalArgumentException(
                    "Insufficient prepaid balance");
        }

        balance = balance.subtract(amount);
    }
}
