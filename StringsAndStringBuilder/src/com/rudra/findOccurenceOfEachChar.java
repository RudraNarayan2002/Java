package com.rudra;

import java.util.HashMap;
import java.util.Map;

public class findOccurenceOfEachChar {
    public static void main(String[] args) {
        String str = "hello";
        char[] chars = str.toCharArray();
        Map<Character, Integer> map = new HashMap();
        for (Character ch: chars) {
             if(!map.containsKey(ch)){
                 map.put(ch, 1);
             }else{
                 int value = map.get(ch);
                 map.put(ch, value+1);
             }
        }
        System.out.println(map);
    }
}
