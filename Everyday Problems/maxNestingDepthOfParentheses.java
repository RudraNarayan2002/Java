//https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
public class maxNestingDepthOfParentheses {
    public static void main(String[] args) {
      String str = "(1+(2*3)+((8)/4))+1";
      System.out.println(maxDepth(str));
    }
    public static int maxDepth(String s){
        int count = 0; // count current depth of "()"
        int max = 0; // count max depth of "()"

        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '('){
                count++;
            }else if(s.charAt(i) == ')'){
                count--;
            }
            max = Math.max(count, max);
        }
        return max;
    }
}
