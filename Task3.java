import java.util.Scanner;

public class Task3 {

    public static void displaySortedNumbers(double a, double b, double c) {
        double temp;

        if (a > b) { temp = a; a = b; b = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        if (a > b) { temp = a; a = b; b = temp; }

        System.out.println(a + " " + b + " " + c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double z = sc.nextDouble();

        displaySortedNumbers(x, y, z);
    }
}
