public class rotationString {
    public static void main(String[] args) {
        boolean ans = isRotatedVersion("abcd", "bcda");
        System.out.println(ans);
    }
    public static boolean isRotatedVersion(String str, String rotatedString){
        if(str == null || rotatedString == null){
            return false;
        } else if (str.length() != rotatedString.length()) {
            return false;
        }else{
            String concatenated = str+str;
            return concatenated.contains(rotatedString);
        }
    }
}
