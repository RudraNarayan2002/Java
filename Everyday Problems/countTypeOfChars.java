import java.util.Arrays;

public class countTypeOfChars {
    public static void main(String[] args) {
        String s = "#GeeKs01fOr@gEEks07";
        System.out.println(Arrays.toString(count(s)));
    }
    public static int[] count (String s){
        // your code here
        int[] arr = new int[4];
        int ul = 0, ll = 0, nc = 0, sc = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) >= 65 && s.charAt(i) <= 90){
                arr[0]++;
            }
            if(s.charAt(i) >= 97 && s.charAt(i) <= 122){
                arr[1]++;
            }
            if(Character.isDigit(s.charAt(i))){
                arr[2]++;
            }
            if(!Character.isDigit(s.charAt(i)) && !Character.isLetter(s.charAt(i))
                    && !Character.isWhitespace(s.charAt(i))){
                arr[3]++;
            }
        }
        return arr;
    }
}
