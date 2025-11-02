//https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/

public class minAddToMakeValidParenthesis {
    public static void main(String[] args) {
       String str = "(()())((((";
       System.out.println(minAddToMakeValid(str));
    }
    public static int minAddToMakeValid(String s) {
        int openReq = 0;
        int closeReq = 0;

        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '('){
                closeReq++;
            }else{
                if(closeReq == 0){
                    openReq++;
                }else{
                    closeReq--;
                }
            }
        }
        return openReq + closeReq;
    }
}
