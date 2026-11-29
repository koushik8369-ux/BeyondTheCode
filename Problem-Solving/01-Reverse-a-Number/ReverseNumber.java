
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long original = num;
        long value = num;
        long reverse = 0;

        int sign = value < 0 ? -1 : 1;

        if (value < 0) {
            value = -value;
        }

        while (value > 0) {
            long digit = value % 10;
            reverse = reverse * 10 + digit;
            value = value / 10;
        }

        reverse = reverse * sign;

        if (reverse > Integer.MAX_VALUE ||
            reverse < Integer.MIN_VALUE) {

            System.out.println("Integer overflow!");

        } else {
            System.out.println("Reversed number: " + reverse);

            if (original == reverse) {
                System.out.println("Palindrome number!");
            } else {
                System.out.println("Not a palindrome number!");
            }
        }

        sc.close();
    }
}
