package com.rudra;

import java.util.HashMap;
import java.util.Collection;

public class findFIrstNonRepeatedChar {
    public static void main(String[] args) {
        //Approach 1: without using collections
        String str = "AABCBDEEEFFF";
        for (int i = 0; i < str.length(); i++) {
            boolean unique = true;
            for (int j = 0; j < str.length(); j++) {
                if(i != j && str.charAt(i) == str.charAt(j)){
                    unique = false;
                }
            }
            if(unique){
                System.out.println(str.charAt(i));
                break;
            }
        }


        //Approach 2: with using collections:
        HashMap<Character, Integer> map = new HashMap();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) + 1);
            }else {
                map.put(ch, 1);
            }
        }
        System.out.println(map);
//        for(int key : map.keySet()){
//             if(key.get(key) == 1){
//                 System.out.println(key.get());
//                 break;
//             }
//        }
    }
}

