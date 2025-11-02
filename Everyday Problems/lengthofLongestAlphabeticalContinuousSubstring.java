public class lengthofLongestAlphabeticalContinuousSubstring {
    public static void main(String[] args) {
        String str = "z";
        System.out.println(longestContinuousSubstring(str));
    }
    public static int longestContinuousSubstring(String s) {
        int longest = 0, current = 1;
        if(s.length() == 1) return 1;
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i) - s.charAt(i-1) == 1)
                current++;
            else
                current = 1;

            longest = Math.max(current, longest);
        }
        return longest;
    }
}
