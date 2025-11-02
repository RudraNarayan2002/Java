import java.util.Arrays;

public class anagramStrings {
    public static void main(String[] args) {
        String str1 = "Ram";
        String str2 = "defsmar";

        System.out.println(isAnagram(str1, str2));
    }
    public static boolean isAnagram(String str1, String str2){
        if(str1.length() != str2.length()){
            return false;
        }
        char str3[] = str1.toLowerCase().toCharArray();
        char str4[] = str2.toLowerCase().toCharArray();

        Arrays.sort(str3);
        Arrays.sort(str4);
        return Arrays.equals(str3, str4);

    }
}
