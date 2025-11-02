//https://www.hackerrank.com/challenges/camelcase/problem?isFullScreen=true
public class countWordsfromCamelCase {
    public static void main(String[] args) {
       String str = "oneTwoThree";
        System.out.println(camelcase(str));
    }
    public static int camelcase(String s) {
        int n = s.length();
        int i = 0;
        int count = 0;
        while(i < n){
            char ch = s.charAt(i);
            if(Character.isUpperCase(ch)){
                count++;
            }
            i++;
        }
        return count+1;
    }
}

