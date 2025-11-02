public class detectCapital {
    public static void main(String[] args) {
        String w = "g";
        System.out.println(detectCapitalUse(w));
    }
    public static boolean detectCapitalUse(String word) {
        String temp = word.toUpperCase();
        String temp2 = word;
        int len = word.length();
        boolean flag = true;
        for(int i=0; i<len; i++){
            if(temp.charAt(i) != temp2.charAt(i)) {
                flag = false;
                break;
            }
        }
        return flag;
    }
}

//class HelloWorld {
//    public static void main(String[] args) {
//        String w = "hello";
//        int len = w.length();
//        boolean flag = true;
//        for(int i=0; i<len; i++){
//            char ch = w.charAt(i);
//            if(Character.isLowerCase(ch)){
//                flag = true;
//            }else{
//                flag = false;
//            }
//        }
//        System.out.println(flag);
//
//
//        boolean flag2 = true;
//        for(int i=0; i<len; i++){
//            char ch = w.charAt(i);
//            if(Character.isUpperCase(ch)){
//                flag2 = true;
//            }else{
//                flag2 = false;
//            }
//        }
//        System.out.println(flag2);
//    }
//}