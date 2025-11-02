//https://leetcode.com/problems/shuffle-the-array/
import java.util.Arrays;

public class shuffleArray {
    public static void main(String[] args) {
        int[] arr = {2,5,1,3,4,7};
        int a = 3;
        System.out.println(Arrays.toString(shuffle(arr, a)));
    }
    public static int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2*n];
        int j = 0;
        for(int i = 0; i < nums.length; i += 2){
            ans[i] = nums[j];
            ans[i + 1] = nums[j + n];
            j++;
        }
        return ans;
    }
}
