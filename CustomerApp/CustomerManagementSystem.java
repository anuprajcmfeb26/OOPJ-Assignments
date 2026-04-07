import java.time.LocalDate;
import java.util.*;

public class CustomerManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerOperationsImpl service = new CustomerOperationsImpl();

        boolean exit = false;

        while (!exit) {

            System.out.println("\n1 Sign Up");
            System.out.println("2 Sign In");
            System.out.println("3 Change Password");
            System.out.println("4 Unsubscribe");
            System.out.println("5 Display All Customers");
            System.out.println("6 Delete Customers by Plan");
            System.out.println("7 Sort by DOB");
            System.out.println("8 Sort by Email");
            System.out.println("9 Sort by Plan & Last Name");
            System.out.println("0 Exit");

            try {

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // buffer clear

                switch (choice) {

                    case 1:

                        System.out.println("Enter firstName lastName email password amount dob(yyyy-mm-dd) plan");

                        String fn = sc.next();
                        String ln = sc.next();
                        String email = sc.next();
                        String pass = sc.next();
                        double amt = sc.nextDouble();
                        LocalDate dob = LocalDate.parse(sc.next());
                        String planStr = sc.next();

                        ValidationRules.validateEmail(email, service.getMap());

                        ServicePlan plan =
                                ValidationRules.validatePlan(planStr);

                        ValidationRules.validateAmount(amt, plan);

                        ValidationRules.validatePassword(pass);

                        Customer c =
                                new Customer(fn, ln, email, pass, amt, dob, plan);

                        service.signUp(c);

                        System.out.println("Customer Registered Successfully!");
                        break;

                    case 2:

                        System.out.println("Enter email and password");

                        System.out.println(service.signIn(
                                sc.next(),
                                sc.next()));

                        break;

                    case 3:

                        System.out.println("Enter email oldPassword newPassword");

                        service.changePassword(
                                sc.next(),
                                sc.next(),
                                sc.next());

                        System.out.println("Password changed successfully!");
                        break;

                    case 4:

                        System.out.println("Enter email");

                        service.unsubscribe(sc.next());

                        System.out.println("Customer removed successfully!");
                        break;

                    case 5:

                        service.getAllCustomers()
                                .forEach(System.out::println);

                        break;

                    case 6:

                        System.out.println("Enter plan");

                        service.deleteCustomersByPlan(
                                ServicePlan.valueOf(sc.next().toUpperCase()));

                        System.out.println("Customers deleted for given plan.");
                        break;

                    case 7:

                        service.getAllCustomers()
                                .stream()
                                .sorted(Comparator.comparing(Customer::getDob))
                                .forEach(System.out::println);

                        break;

                    case 8:

                        service.getAllCustomers()
                                .stream()
                                .sorted(Comparator.comparing(Customer::getEmail))
                                .forEach(System.out::println);

                        break;

                    case 9:

                        service.getAllCustomers()
                                .stream()
                                .sorted(Comparator
                                        .comparing(Customer::getPlan)
                                        .thenComparing(Customer::getLastName))
                                .forEach(System.out::println);

                        break;

                    case 0:
                        exit = true;
                        System.out.println("Exiting Application...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); // clear buffer to avoid infinite loop
            }
        }

        sc.close();
    }
}