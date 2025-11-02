package Strings;

import java.util.ArrayList;

public class SubSeq {
    public static void main(String[] args) {
        subseq("", "abc");
        System.out.println(subseqRet("", "abc"));
        subseqAscii("", "abc");
        System.out.println(subseqAsciiRet("", "abc"));

    }
    static void subseq(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            System.out.println(processed);
            return;
        }

        char ch = unProcessed.charAt(0);

        subseq(processed + ch, unProcessed.substring(1));
        subseq(processed, unProcessed.substring(1));
    }

    static ArrayList<String> subseqRet(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(processed);
            return list;
        }

        char ch = unProcessed.charAt(0);

        ArrayList<String> left =  subseqRet(processed + ch, unProcessed.substring(1));
        ArrayList<String> right =  subseqRet(processed, unProcessed.substring(1));

        left.addAll(right);
        return left;
    }

    static void subseqAscii(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            System.out.println(processed);
            return;
        }

        char ch = unProcessed.charAt(0);

        subseqAscii(processed + ch, unProcessed.substring(1));
        subseqAscii(processed, unProcessed.substring(1));
        subseqAscii(processed + (ch+0), unProcessed.substring(1));
    }

    static ArrayList<String> subseqAsciiRet(String processed, String unProcessed){
        if(unProcessed.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(processed);
            return list;
        }

        char ch = unProcessed.charAt(0);

        ArrayList<String> first =  subseqAsciiRet(processed + ch, unProcessed.substring(1));
        ArrayList<String> second =  subseqAsciiRet(processed, unProcessed.substring(1));
        ArrayList<String> third =  subseqAsciiRet(processed + (ch+0), unProcessed.substring(1));


        first.addAll(second);
        first.addAll(third);
        return first;
    }
}
