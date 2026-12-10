package steps;

import ev.Customer;
import ev.CustomerManager;
import ev.PrepaidAccountManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.*;

public class ViewCustomerAccountsSteps {

    private final CustomerManager customerManager =
            new CustomerManager();

    private final PrepaidAccountManager accountManager =
            new PrepaidAccountManager(customerManager);

    private BigDecimal displayedBalance;
    private List<BigDecimal> displayedTopUps;

    @Given("customer {string} has a prepaid balance of {bigdecimal} for owner review")
    public void customerHasBalance(
            String customerId, BigDecimal balance) {

        customerManager.registerCustomer(
                new Customer(customerId,
                        "Anna", "Bauer", "anna@example.com"));

        accountManager.createAccount(customerId);

        if (balance.signum() > 0) {
            accountManager.topUp(customerId, balance);
        }
    }

    @When("the owner views the balance of customer {string}")
    public void ownerViewsBalance(String customerId) {

        displayedBalance =
                accountManager.getBalance(customerId);
    }

    @Then("the prepaid balance displayed to the owner should be {bigdecimal}")
    public void displayedBalanceShouldBe(
            BigDecimal expectedBalance) {

        assertNotNull(displayedBalance);

        assertEquals(0,
                expectedBalance.compareTo(displayedBalance));
    }

    @Given("customer {string} has made {int} top-ups")
    public void customerHasMadeTopUps(
            String customerId, int number) {

        customerManager.registerCustomer(
                new Customer(customerId,
                        "Anna", "Bauer", "anna@example.com"));

        accountManager.createAccount(customerId);

        for (int i = 0; i < number; i++) {

            accountManager.topUp(customerId,
                    new BigDecimal("25.00"));
        }
    }

    @When("the owner views the top-up history of customer {string}")
    public void ownerViewsTopUpHistory(String customerId) {

        displayedTopUps =
                accountManager.getTopUpHistory(customerId);
    }

    @Then("{int} top-ups should be displayed")
    public void topUpsShouldBeDisplayed(int number) {

        assertNotNull(displayedTopUps);
        assertEquals(number, displayedTopUps.size());
    }
}

