//https://www.hackerrank.com/challenges/string-construction/problem?isFullScreen=true
public class stringConstruction {
    public static void main(String[] args) {
        String str = "abcd";
        System.out.println(stringConstruction(str));
    }
    public static int stringConstruction(String s) {

        if(s.length() == 0)
            return 0;

        int count = 0;
        char[] ch = s.toCharArray();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(sb.toString().contains(String.valueOf(ch[i])) == false){
                sb.append(ch[i]);
                count++;
                continue;
            }
        }
        return count;
    }
}
