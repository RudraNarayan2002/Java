public class countPalindromicString {
    public static void main(String[] args) {
        String s = "aaa";
        System.out.println(countSubstrings(s));
    }
    public static int countSubstrings(String s) {
        int count = 0;
        for(int i=0; i<s.length(); i++){
            for(int j=i+1; j<=s.length(); j++){
                String ss = s.substring(i,j);
                if(isPalindrome(ss) == true){
                    count++;
                }
            }
        }
        return count;
    }
    public static boolean isPalindrome(String str){
        char[] arr = str.toCharArray();
        String temp = "";
        for(int k=arr.length-1; k>=0; k--){
            temp += arr[k];
        }
        if(str.equals(temp)) return true;
        else return false;
    }
}
