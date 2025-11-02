public class validPalindrome {
    public static void main(String[] args) {
          String str1 = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(str1));
    }
    public static boolean isPalindrome(String s) {
        if(s == null){
            return false;
        }
        String str2 = s.toLowerCase();
        str2 = str2.replaceAll("[^a-z0-9]", "");
        int i = 0;
        int j = str2.length()-1;
        while(i<j){
            if(str2.charAt(i) == str2.charAt(j)){
                i++;
                j--;
            }else{
                return false;
            }
        }
        return true;
    }
}
