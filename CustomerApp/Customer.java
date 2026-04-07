// Customer.java
import java.time.LocalDate;

public class Customer {

    private static int counter = 1;

    private int customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private double registrationAmount;
    private LocalDate dob;
    private ServicePlan plan;

    public Customer(String firstName, String lastName, String email,
                    String password, double registrationAmount,
                    LocalDate dob, ServicePlan plan) {

        this.customerId = counter++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.registrationAmount = registrationAmount;
        this.dob = dob;
        this.plan = plan;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public ServicePlan getPlan() {
        return plan;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getLastName() {
        return lastName;
    }

    public String toString() {
        return customerId + " " + firstName + " " + lastName + " " +
                email + " " + plan + " " + dob;
    }
}
