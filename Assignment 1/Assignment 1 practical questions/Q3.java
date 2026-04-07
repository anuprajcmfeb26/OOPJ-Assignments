/*
Q3. Convert int → double and double → int
*/

public class Q3 {
    public static void main(String[] args) {

        int a = 10;
        double d = a;   // automatic conversion

        double x = 20.75;
        int y = (int) x; // explicit casting

        System.out.println("int to double: " + d);
        System.out.println("double to int: " + y);
    }
}



