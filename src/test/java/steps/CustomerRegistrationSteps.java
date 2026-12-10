
package steps;

import ev.Customer;
import ev.CustomerManager;
import ev.PrepaidAccountManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class CustomerRegistrationSteps {

    private final CustomerManager customerManager =
            new CustomerManager();

    private final PrepaidAccountManager accountManager =
            new PrepaidAccountManager(customerManager);

    private boolean registrationRejected;

    @Given("no customer with ID {string} exists")
    public void noCustomerExists(String customerId) {

        assertFalse(customerManager.customerExists(customerId));
    }

    @When("the customer registers with ID {string}, first name {string}, last name {string} and email {string}")
    public void registerCustomer(
            String customerId,
            String firstName,
            String lastName,
            String email) {

        customerManager.registerCustomer(
                new Customer(customerId,
                        firstName, lastName, email));
    }

    @Then("customer {string} should exist")
    public void customerShouldExist(String customerId) {

        assertTrue(customerManager.customerExists(customerId));
    }

    @Given("a customer with ID {string} already exists")
    public void customerAlreadyExists(String customerId) {

        customerManager.registerCustomer(
                new Customer(customerId,
                        "Anna", "Bauer", "anna@example.com"));
    }

    @When("another customer attempts to register with ID {string}")
    public void registerDuplicateCustomer(String customerId) {

        try {
            customerManager.registerCustomer(
                    new Customer(customerId,
                            "Thomas", "Weber",
                            "thomas@example.com"));

            registrationRejected = false;

        } catch (IllegalArgumentException e) {
            registrationRejected = true;
        }
    }

    @Then("the customer registration should be rejected")
    public void registrationShouldBeRejected() {

        assertTrue(registrationRejected);
    }

    @When("a prepaid account is created for customer {string}")
    public void createPrepaidAccount(String customerId) {

        accountManager.createAccount(customerId);
    }

    @Then("customer {string} should have a prepaid account")
    public void customerShouldHaveAccount(String customerId) {

        assertTrue(accountManager.hasAccount(customerId));
    }

    @Then("the prepaid balance of customer {string} should be {bigdecimal}")
    public void prepaidBalanceShouldBe(
            String customerId, BigDecimal expectedBalance) {

        BigDecimal actualBalance =
                accountManager.getBalance(customerId);

        assertEquals(0,
                expectedBalance.compareTo(actualBalance));
    }
}

