
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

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

            System.out.println("Integer overflow! Reversed number is too large.");

        } else {
            System.out.println("Reversed number: " + reverse);
        }

        sc.close();
    }
}
