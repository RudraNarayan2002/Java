package Strings;

public class Stream {
    public static void main(String[] args) {
        skip("", "baccadh");
        System.out.println(skip("baccadh"));
        System.out.println(skipApple("bacapplecdah"));
        System.out.println(skipAppNotApple("bacapplecdah"));
        System.out.println(skipAppNotApple("bacapplcdah"));

    }
    static void skip(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            System.out.println(processed);
            return;
        }

        char ch = unProcessed.charAt(0);

        if(ch == 'a'){
            skip(processed, unProcessed.substring(1));
        }else {
            skip(processed + ch, unProcessed.substring(1));
        }
    }

    static String skip(String unProcessed){
        if(unProcessed.isEmpty()){
            return "";
        }

        char ch = unProcessed.charAt(0);

        if(ch == 'a'){
           return skip(unProcessed.substring(1));
        }else {
            return ch + skip( unProcessed.substring(1));
        }
    }

    static String skipApple(String unProcessed){
        if(unProcessed.isEmpty()){
            return "";
        }
        if(unProcessed.startsWith("apple")){
            return skipApple(unProcessed.substring(5));
        }else {
            return unProcessed.charAt(0) + skipApple(unProcessed.substring(1));
        }
    }

    static String skipAppNotApple(String unProcessed){
        if(unProcessed.isEmpty()){
            return "";
        }
        if(unProcessed.startsWith("app") && !unProcessed.startsWith("apple")){
            return skipAppNotApple(unProcessed.substring(3));
        }else {
            return unProcessed.charAt(0) + skipAppNotApple(unProcessed.substring(1));
        }
    }
}
