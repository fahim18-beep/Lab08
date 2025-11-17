import java.util.Scanner;

public class Task6 {

    public static String capitalize(String word) {
        if (word.length() == 0)
            return word;

        char first = word.charAt(0);
        char upper = (char)(first - 32); // convert to uppercase manually

        String rest = "";
        int i = 1;
        while (i < word.length()) {
            rest = rest + word.charAt(i);
            i++;
        }

        return upper + rest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a lowercase sentence: ");
        String line = sc.nextLine();

        String result = "";
        String word = "";

        int i = 0;
        while (i < line.length()) {
            char ch = line.charAt(i);

            if (ch == ' ') {
                result = result + capitalize(word) + " ";
                word = "";
            } else {
                word = word + ch;
            }
            i++;
        }

        result = result + capitalize(word);

        System.out.println(result);
    }
}
