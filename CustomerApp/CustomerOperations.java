// CustomerOperations.java
import java.util.List;

public interface CustomerOperations {

    void signUp(Customer c) throws CustomerException;

    Customer signIn(String email, String password)
            throws CustomerException;

    void changePassword(String email, String oldPass, String newPass)
            throws CustomerException;

    void unsubscribe(String email) throws CustomerException;

    List<Customer> getAllCustomers();

    void deleteCustomersByPlan(ServicePlan plan);
}