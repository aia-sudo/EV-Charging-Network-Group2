package ev;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CustomerManager {

    private final Map<String, Customer> customers =
            new LinkedHashMap<>();

    public void registerCustomer(Customer customer) {

        if (customers.containsKey(customer.getCustomerId())) {
            throw new IllegalArgumentException(
                    "Customer already exists");
        }

        customers.put(customer.getCustomerId(), customer);
    }

    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    public boolean customerExists(String customerId) {
        return customers.containsKey(customerId);
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }
}
