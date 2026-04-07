/*
Q5. Print next and previous character
*/

public class Q5 {
    public static void main(String[] args) {

        char ch = 'B';

        char next = (char)(ch + 1);
        char prev = (char)(ch - 1);

        System.out.println("Next: " + next);
        System.out.println("Previous: " + prev);
    }
}


