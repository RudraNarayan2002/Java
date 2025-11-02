//https://leetcode.com/problems/sum-of-squares-of-special-elements/description/
import java.util.ArrayList;

public class sumofSquaresofSpecialElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        System.out.println(sumOfSquares(arr));
//        sumOfSquares(arr);
    }

    public static int sumOfSquares(int[] nums) {
        int sum = 0;
        int n = nums.length;
//        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(n % (i+1) == 0){
                sum += nums[i] * nums[i];
//                System.out.println(sum);
//                list.add(nums[i]);
            }
        }
//        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i));
//        }
        return sum;
    }
}
