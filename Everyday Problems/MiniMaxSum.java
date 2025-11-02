import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MiniMaxSum {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(7);
        arr.add(69);
        arr.add(2);
        arr.add(221);
        arr.add(8974);
        miniMaxSum(arr);
    }
    public static void miniMaxSum(List<Integer> arr) {
        // Write your code here
        long minSum = 0;
        long maxSum = 0;
        Collections.sort(arr);
        for(int i=0; i<arr.size()-1; i++){
            minSum += arr.get(i);
        }
        for(int i=1; i<arr.size(); i++){
            maxSum += arr.get(i);
        }
        System.out.println(minSum+" "+maxSum);
    }

}
