import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Consumer Number: ");
        int number = sc.nextInt();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 5;
        }
        else if (units <= 200) {
            bill = (100 * 5) + (units - 100) * 7;
        }
        else {
            bill = (100 * 5) + (100 * 7) + (units - 200) * 10;
        }

        if (bill > 1500) {
            bill = bill + (bill * 0.05);
        }

        System.out.println("\n--- Electricity Bill ---");
        System.out.println("Name: " + name);
        System.out.println("Consumer No: " + number);
        System.out.println("Units: " + units);
        System.out.println("Total Bill: Rs." + bill);

        sc.close();
    }
}
