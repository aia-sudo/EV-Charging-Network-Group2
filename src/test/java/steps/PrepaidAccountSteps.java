package steps;

import ev.Customer;
import ev.CustomerManager;
import ev.PrepaidAccountManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class PrepaidAccountSteps {

    private final CustomerManager customerManager =
            new CustomerManager();

    private final PrepaidAccountManager accountManager =
            new PrepaidAccountManager(customerManager);

    private String currentCustomerId;
    private BigDecimal displayedBalance;

    @Given("customer {string} has a prepaid balance of {bigdecimal}")
    public void customerHasPrepaidBalance(
            String customerId, BigDecimal balance) {

        currentCustomerId = customerId;

        customerManager.registerCustomer(
                new Customer(customerId,
                        "Anna", "Bauer", "anna@example.com"));

        accountManager.createAccount(customerId);

        if (balance.signum() > 0) {
            accountManager.topUp(customerId, balance);
        }
    }

    @When("the customer tops up the account by {bigdecimal}")
    public void customerTopsUpAccount(BigDecimal amount) {

        accountManager.topUp(currentCustomerId, amount);
    }

    @When("the customer views the prepaid balance")
    public void customerViewsBalance() {

        displayedBalance =
                accountManager.getBalance(currentCustomerId);
    }

    @Then("the displayed prepaid balance should be {bigdecimal}")
    public void displayedBalanceShouldBe(BigDecimal expectedBalance) {

        assertEquals(0,
                expectedBalance.compareTo(displayedBalance));
    }
    @Then("the updated prepaid balance of customer {string} should be {bigdecimal}")
    public void updatedBalanceShouldBe(
            String customerId, BigDecimal expectedBalance) {

        assertEquals(0, expectedBalance.compareTo(
                accountManager.getBalance(customerId)));
    }
}

