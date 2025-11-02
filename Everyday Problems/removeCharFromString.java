public class removeCharFromString {
    public static void main(String[] args) {
        String abc = "1234hurhkfehrkgu59505tnjerg";
        System.out.println(removeCharacters(abc));
    }
    public static String removeCharacters(String S) {
        // code here
        int n = S.length();
        String res = "";
        for(int i=0; i<n; i++){
//            char c = S.charAt(i);
            String b = String.valueOf(S.charAt(i));
            if(b.matches("[0-9]")){
                res += b;
            }
        }
        return res;
    }
}
