import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input handling
        int N = scanner.nextInt();
        scanner.nextLine(); // Consume the newline
        String[] A = scanner.nextLine().split(" ");

        // Output the result
        int result = findMessages(N, A);
        System.out.println(result);

        // Close the scanner
        scanner.close();
    }

    public static int findMessages(int N, String[] A) {
        Set<String> encodedStrings = new HashSet<>();
        Set<String> originalStrings = new HashSet<>();

        for (String string : A) {
            // Reverse the string to get the encoded version
            String encodedString = new StringBuilder(string).reverse().toString();

            if (originalStrings.contains(encodedString)) {
                // If the encoded string is already in the original set, remove it
                originalStrings.remove(encodedString);
            } else {
                // Add the original string and its encoded version to the sets
                originalStrings.add(string);
                encodedStrings.add(encodedString);
            }
        }

        // The minimum number of strings Alice could have started with is the size of the original set
        return originalStrings.size();
    }
}
