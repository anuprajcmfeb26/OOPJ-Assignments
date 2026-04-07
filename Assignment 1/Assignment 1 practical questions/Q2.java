
/*
Q2. Take two numbers (int and double) and perform addition, division and type casting to int.
*/

public class Q2 {
    public static void main(String[] args) {

        int a = 10;
        double b = 3.5;

        double add = a + b;
        double div = a / b;

        int cast = (int) div;

        System.out.println("Addition: " + add);
        System.out.println("Division: " + div);
        System.out.println("Type cast to int: " + cast);
    }
}

