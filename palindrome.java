import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== QUICK PALINDROME CHECKER ===");
        System.out.print("Enter a word: ");
        String word = scanner.next().toLowerCase();

        // Reverse the string and compare with original
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i); // Add each character individually
        }

        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reversed);

        if (word.equals(reversed)) {
            System.out.println("Palindrome! ✓");
        } else {
            System.out.println("Not a palindrome! ✗");
        }

        scanner.close();
    }
}
