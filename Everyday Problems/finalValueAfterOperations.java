//https://leetcode.com/problems/final-value-of-variable-after-performing-operations/

public class finalValueAfterOperations {
    public static void main(String[] args) {
       String[] operations = {"++X","++X","X++"};
        System.out.println(finalValueAfterOperations(operations));
    }
    public static int finalValueAfterOperations(String[] operations) {
//        int res = 0;
//        for(int i=0; i<operations.length; i++){
//            if(operations[i] == "++X" || operations[i] == "X++"){
//                res += 1;
//            }else if(operations[i] == "--X" || operations[i] == "X--"){
//                res -= 1;
//            }
//        }
//        return res;

        int sum = 0;
        for (String s : operations) {
            if (s.charAt(1) == '+') {
                sum++;
            } else {
                sum--;
            }
        }
        return sum;

// The index 1 of each given strings are always operation '+' or '-'
// Just calculate the result according to the mapping characters.
// -> If index 1 of string is '+', plus result.
// -> If index 1 of string is '-', minus result.
// we went through the given array. So the time complexity is O(n)
// we didn't declare any other extra space. So the space complexity is O(1)
    }
}
