// Question: Financial Calculator using Bounded Generics
// Create a method that accepts only subclasses of Number
// Calculate Sum and Average of numbers

import java.util.*;

public class FinancialCalculator {

    // Bounded Generic Method
    public static <T extends Number> void calculate(List<T> numbers) {

        double sum = 0;

        for(T num : numbers) {
            sum += num.doubleValue();
        }

        double average = sum / numbers.size();

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }

    public static void main(String[] args) {

        List<Integer> transactions = Arrays.asList(100, 200, 300);
        List<Double> salaries = Arrays.asList(5000.5, 6200.75, 7100.25);

        System.out.println("Transaction Data:");
        calculate(transactions);

        System.out.println("\nSalary Data:");
        calculate(salaries);
    }
}