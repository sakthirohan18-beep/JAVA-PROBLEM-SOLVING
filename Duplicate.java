import java.util.Scanner;

public class Duplicate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = scanner.nextLine();
        int[] freq = new int[256];
        int max = 0;
        char maxChar = ' ';

        // Count frequency
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        System.out.println("\nDuplicate characters:");
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 1) {
                System.out.println((char) i + " → " + freq[i]);
            }

            // Track most frequent character
            if (freq[i] > max) {
                max = freq[i];
                maxChar = (char) i;
            }
        }

        System.out.println("\nMost frequent character: " + maxChar + " → " + max);

        System.out.println("\nNon-repeating characters:");
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                System.out.println(str.charAt(i));
            }
        }
    }
}
