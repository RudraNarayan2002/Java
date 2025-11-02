// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.ArrayList;
import java.util.HashMap;

class longPressedName {
    public static void main(String[] args) {
        String name = "saeed";
        String typed = "ssaaedd";
        System.out.println(isLongPressedName(name, typed));
    }
    public static boolean isLongPressedName(String name, String typed) {
        int i=1 , j=1;

        //Checking the first character
        if(name.charAt(0) != typed.charAt(0))
            return false;


        //Traversing the Strings using two pointer
        while(i<name.length() && j<typed.length()){
            if(name.charAt(i) == typed.charAt(j)){
                i++;
                j++;
            }

            else {
                if(typed.charAt(j) == typed.charAt(j-1))
                    j++;

                else
                    return false;
            }
        }


        //Case 1 : i and j both reached end of the String
        if(i == name.length() && j == typed.length())
            return true;

            //Case 2 : First word is not yet complete traversed. The second word is complete
        else if(i != name.length() && j == typed.length())
            return false;

            //Case 3: First word complete. The second word still has some characters left.
        else{
            while(j != typed.length()){
                if(typed.charAt(j) == typed.charAt(j-1))
                    j++;

                else
                    return false;
            }
        }
        return true;
    }
    }




    /**APPROACH 1 WRONG:
     *  HashMap<Character,Integer> map2 = new HashMap<>();
     *         for(int i=0; i<name.length(); i++){
     *             char c = name.charAt(i);
     *             if(map1.containsKey(c)){
     *                 map1.put(c, map1.getOrDefault(c, 0)+1);
     *             }else{
     *                 map1.put(c, 1);
     *             }
     *         }
     *         for(int i=0; i<typed.length(); i++){
     *             char c = typed.charAt(i);
     *             if(map2.containsKey(c)){
     *                 map2.put(c, map2.getOrDefault(c, 0)+1);
     *             }else{
     *                 map2.put(c, 1);
     *             }
     *         }
     * //        System.out.println(map1);
     * //        System.out.println(map2);
     *         ArrayList<Integer> list1 = new ArrayList<>();
     *         ArrayList<Integer> list2 = new ArrayList<>();
     *         for(HashMap.Entry<Character, Integer> entry:map1.entrySet()){
     *             list1.add(map1.get(entry.getKey()));
     *         }
     *         for(HashMap.Entry<Character, Integer> entry:map2.entrySet()){
     *             list2.add(map2.get(entry.getKey()));
     *         }
     *         System.out.println(list1);
     *         System.out.println(list2);
     *         for(int k=0; k<list1.size(); k++){
     *             if(list1.get(k) <= list2.get(k)){
     *                 System.out.println("True");
     *             }else{
     *                 System.out.println("false");
     *             }
     *
     *
     *
     *
     *             APPROACH 2 WRONG:
     *              HashMap<Character,Integer> map = new HashMap<>();
     *
     *         for (int i = 0; i < name.length(); i++) {
     *             map.put(name.charAt(i), map.getOrDefault(name.charAt(i), 0)+1);
     *         }
     *         for(int i = 0; i < typed.length(); i++) {
     *             if(!map.containsKey(typed.charAt(i))) {
     *                 return false;
     *             } else {
     *                 map.put(typed.charAt(i), map.get(typed.charAt(i))-1);
     *             }
     *         }
     *
     *         for(int n : map.values()) {
     *             if(n > 0) {
     *                 return false;
     *             }
     *
     *         }
     *         return true;*/