// ValidationRules.java
import java.util.Map;

public class ValidationRules {

    public static void validateEmail(String email, Map<String, Customer> map)
            throws CustomerException {

        if (!email.contains("@") ||
                !(email.endsWith(".com") ||
                  email.endsWith(".org") ||
                  email.endsWith(".net"))) {

            throw new CustomerException("Invalid Email Format");
        }

        if (map.containsKey(email))
            throw new CustomerException("Duplicate Email");
    }

    public static ServicePlan validatePlan(String plan)
            throws CustomerException {

        try {
            return ServicePlan.valueOf(plan.toUpperCase());
        } catch (Exception e) {
            throw new CustomerException("Invalid Plan");
        }
    }

    public static void validateAmount(double amount, ServicePlan plan)
            throws CustomerException {

        if (amount != plan.getCharges())
            throw new CustomerException("Registration amount mismatch");
    }

    public static void validatePassword(String password)
            throws CustomerException {

        if (password.length() < 6 ||
                !password.matches(".*[0-9].*") ||
                !password.matches(".*[@#$%].*")) {

            throw new CustomerException("Weak Password");
        }
    }
}