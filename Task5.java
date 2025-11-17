import java.util.Scanner;

public class Task5 {

    public static int countLetters(String s) {
        int count = 0;
        int i = 0;

        while (i < s.length()) {
            char ch = s.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
                count++;
            i++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Number of letters = " + countLetters(str));
    }
}
