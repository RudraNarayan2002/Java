public class countCommonSubsequences {
    public static int CommonSubsequencesCount(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();

        // To store previous computations of subproblems
        int[] prev = new int[n2 + 1];

        // For each character of S
        for (int i = 1; i <= n1; i++) {
            int[] curr = new int[n2 + 1];

            // For each character in T
            for (int j = 1; j <= n2; j++) {
                // If characters are same in both the strings
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    curr[j] = 1 + curr[j - 1] + prev[j];
                } else {
                    curr[j] = curr[j - 1] + prev[j] - prev[j - 1];
                }
            }

            // Assigning values for further iterations
            prev = curr;
        }

        // Return the final answer
        return prev[n2];
    }

    // Driver program
    public static void main(String[] args) {
        String s = "ABEF";
        String t = "CADE";

        System.out.println(CommonSubsequencesCount(s, t));
    }
}
