import java.util.Scanner;

public class Task8 {

    public static int countVowels(String s) {
        int count = 0;
        int i = 0;

        while (i < s.length()) {
            char ch = s.charAt(i);
            ch = Character.toLowerCase(ch);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
            i++;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Number of vowels = " + countVowels(str));
    }
}
