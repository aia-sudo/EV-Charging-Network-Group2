package ev;

public class Customer {

    private final String customerId;
    private final String firstName;
    private final String lastName;
    private final String email;

    public Customer(String customerId,
                    String firstName,
                    String lastName,
                    String email) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }
}
