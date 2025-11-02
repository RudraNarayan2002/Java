//https://leetcode.com/problems/sort-array-by-parity/description/
import java.util.Arrays;

public class sortArrayByParity {
    public static void main(String[] args) {
       int[] nums = {3,2,1,4,5,6};
        System.out.println(Arrays.toString(sortArrayByParity(nums)));
    }
    public static int[] sortArrayByParity(int[] nums) {
        int i = 0 ;
        int j = 0;
        while (j<nums.length){
            if(nums[j]%2 == 0){
                int temp = nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j++;
            }
            else {
                j++;
            }
        }
        return nums;
    }
}
