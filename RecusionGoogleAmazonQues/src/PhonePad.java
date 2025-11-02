import java.util.ArrayList;

public class PhonePad {
    public static void main(String[] args) {
//        pad("", "12");
        System.out.println(padRet("", "12"));
        System.out.println(padRet("", "12").size());
        System.out.println(padCount("", "12"));
    }
    static  void pad(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            System.out.println(processed);
            return;
        }
        int digit = unProcessed.charAt(0) - '0'; // this will convert '2' into  2
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char)('a' + i);
            pad(processed + ch, unProcessed.substring(1));
        }
    }

    static ArrayList<String> padRet(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
           ArrayList<String> list  = new ArrayList<>();
           list.add(processed);
           return list;
        }
        int digit = unProcessed.charAt(0) - '0'; // this will convert '2' into  2

        ArrayList<String> list = new ArrayList<>();

        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char)('a' + i);
            list.addAll(padRet(processed + ch, unProcessed.substring(1)));
        }
        return list;
    }

    static  int padCount(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            return 1;
        }
        int count = 0;
        int digit = unProcessed.charAt(0) - '0'; // this will convert '2' into  2
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char)('a' + i);
            count += padCount(processed + ch, unProcessed.substring(1));
        }
        return count;
    }
}
