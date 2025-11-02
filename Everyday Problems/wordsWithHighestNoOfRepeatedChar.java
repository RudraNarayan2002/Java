import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class wordsWithHighestNoOfRepeatedChar {
    public static void main(String[] args) {
           String re = "abcdefghij google microsoft";
           find(re);
    }
    public static void find(String s){
        String[] str = s.split(" ");
        for(int i=0; i<str.length; i++){
            String temp = str[i];
            char[] arr = temp.toCharArray();
            HashMap<Character,Integer> map = new HashMap<>();
            for(char c : arr){
                if(map.containsKey(c)){
                    map.put(c, map.getOrDefault(c,0)+1);
                }else {
                    map.put(c, 1);
                }
            }
//            List<Integer> arr2 = (List<Integer>) map.values();
//            for (int j = 0; j < arr2.size(); j++) {
//                if(arr2.get(j) > 1){
//                    System.out.println("-1");
//                }
//            }
            System.out.println(temp);
        }
    }
}
