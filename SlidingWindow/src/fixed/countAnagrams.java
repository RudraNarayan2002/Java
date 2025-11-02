package fixed;

import java.util.HashMap;

public class countAnagrams {
    public static void main(String[] args) {
        String str = "forxxxorfxxxrof";
        String ptr = "for";
        System.out.println(countAnagramss(str,ptr,ptr.length()));
    }
    public static int countAnagramss(String str, String ptr, int k){
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < ptr.length(); i++) {
            map.put(ptr.charAt(i), map.getOrDefault(ptr.charAt(i), 0)+1);
        }
        int count = map.size();
        int n = str.length();
        int i = 0, j = 0,ans = 0;
        char ch;
        while(j < n){
            ch = str.charAt(j);
            if (map.containsKey(ch)){
                map.put(ch, map.get(ch)-1);
                if(map.get(ch) == 0){
                    count--;
                }
            }
            if(j-i+1 < k){
                j++;
            }else if(j-i+1 == k){
                if(count == 0)
                    ans++;
                char ch1 = str.charAt(i);
                if(map.containsKey(ch1)){
                    map.put(ch1,map.get(ch1)+1);
                    if(map.get(ch1) == 1)
                        count++;
                }
                i++;
                j++;
            }
        }
        return ans;
    }
}
