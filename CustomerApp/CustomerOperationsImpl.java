// CustomerOperationsImpl.java
import java.util.*;

public class CustomerOperationsImpl implements CustomerOperations {

    private Map<String, Customer> customerMap = new HashMap<>();

    public void signUp(Customer c) throws CustomerException {

        if (customerMap.containsKey(c.getEmail()))
            throw new CustomerException("Customer already exists");

        customerMap.put(c.getEmail(), c);
    }

    public Customer signIn(String email, String password)
            throws CustomerException {

        Customer c = customerMap.get(email);

        if (c == null || !c.getPassword().equals(password))
            throw new CustomerException("Invalid email or password");

        return c;
    }

    public void changePassword(String email,
                               String oldPass,
                               String newPass)
            throws CustomerException {

        Customer c = customerMap.get(email);

        if (c == null || !c.getPassword().equals(oldPass))
            throw new CustomerException("Invalid email or password");

        c.setPassword(newPass);
    }

    public void unsubscribe(String email)
            throws CustomerException {

        if (customerMap.remove(email) == null)
            throw new CustomerException("Customer not found");
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customerMap.values());
    }

    public void deleteCustomersByPlan(ServicePlan plan) {

        customerMap.values().removeIf(c -> c.getPlan() == plan);
    }

    public Map<String, Customer> getMap() {
        return customerMap;
    }
}
