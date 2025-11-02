//SLIDING WINDOW APPROACH
//https://practice.geeksforgeeks.org/problems/implement-strstr/1

public class returnFIrstOccurenceOfSecondStringInFIrstString {
    public static void main(String[] args) {
        String s = "abcde";
        String x = "bc";
        System.out.println(strstr(s,x));
    }
    public static int strstr(String s, String x) {
        // Your code here
        //   return s.indexOf(x);
        int k = x.length();
        int n = s.length();
        String str = "";
        int i = 0, j = 0;
        while (j < n) {
            str += s.charAt(j);
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                if (x.equals(str)) {
                    return i;
                }
                str = str.substring(1);
                i++;
                j++;
            }
        }
        return -1;
    }
}
