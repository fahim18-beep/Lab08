import java.util.Scanner;

public class Task1 {
    
    public static int sumDigits(long n) {
        int sum = 0;
        if (n < 0) n = -n;

        while (n != 0) {
            sum = sum + (int)(n % 10);
            n = n / 10;
        }
        return sum;
    }

    public static void reverse(int number) {
        if (number < 0) {
            System.out.print("-");
            number = -number;
        }

        int rev = 0;
        int temp = number;

        while (temp != 0) {
            rev = rev * 10 + (temp % 10);
            temp = temp / 10;
        }

        System.out.println(rev);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        System.out.print("Reversed: ");
        reverse(n);

        System.out.println("Sum of digits = " + sumDigits(n));
    }
}
