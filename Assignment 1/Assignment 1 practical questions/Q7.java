/*
Q1. Write a Java program to find the largest of three numbers.
*/

public class Q7 {
    public static void main(String[] args) {

        int a = 15, b = 30, c = 20;

        if(a >= b && a >= c){
            
            System.out.println("Largest number: " + a);
        }
        else if(b >= a && b >= c){
            System.out.println("Largest number: " + b);
        }
        else{
            System.out.println("Largest number: " + c);
        }
    }
}