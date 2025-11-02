import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class letterCombinationOfPhoneNumber {
    public static void main(String[] args) {
       String str = "23";
       LinkedList<String> list = (LinkedList<String>) letterCombinations(str);
        System.out.println(list);
    }
    public static List<String> letterCombinations(String digits) {
        LinkedList<String> output_arr = new LinkedList();
        if(digits.length() == 0) return output_arr;
        output_arr.add("");
        String[] char_map = new String[] {"0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        for(int i=0; i<digits.length(); i++){
            int index = Character.getNumericValue(digits.charAt(i));
            System.out.print("i - ");
            System.out.println(i);
            while(output_arr.peek().length() == i){
                String permutation = output_arr.remove();
                System.out.print("permutation ");
                System.out.println(permutation);
                for(char c : char_map[index].toCharArray()){
                    System.out.print("permutaion+c ");
                    System.out.println(permutation+c);
                    output_arr.add(permutation+c);
                }
            }
        }
        return output_arr;
    }
}
