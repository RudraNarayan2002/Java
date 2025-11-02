import java.util.ArrayList;
import java.util.HashSet;

public class uniqueMorseCode {
    public static void main(String[] args) {
        String[] words = {"gin", "zen", "gem"};
        System.out.println(uniqueMorseRepresentations(words));
    }


    //O(N^2) - BEATS 38%
    public static int uniqueMorseRepresentations(String[] words) {
        String[] given = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        ArrayList<String> list = new ArrayList<>();
        for(int i=0; i<words.length; i++){
            String res = "";
            String str = words[i];
            for(int j=0; j<str.length(); j++){
                char ab = str.charAt(j);
                res += given[ab- 'a'];
            }
            list.add(res);
        }
        HashSet<String> hs = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            hs.add(list.get(i));
        }
        return hs.size();
    }
}
