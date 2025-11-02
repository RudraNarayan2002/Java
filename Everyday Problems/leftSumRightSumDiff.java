import java.util.Arrays;

public class leftSumRightSumDiff {
    public static void main(String[] args) {
       int[] nums = {10,4,8,3};
        System.out.println(Arrays.toString(leftRigthDifference(nums)));
    }
    public static int[] leftRigthDifference(int[] nums) {
        int[] leftSum = new int[nums.length];
        int[] rightSum = new int[nums.length];

        for(int i=1; i<nums.length; i++){
            leftSum[i] = leftSum[i-1] + nums[i-1];
        }

        for(int j= nums.length-2; j>= 0; j--){
            rightSum[j] = rightSum[j+1] + nums[j+1];
        }

        int[] answer = new int[nums.length];
        for (int k = 0; k < nums.length; k++) {
            answer[k] = Math.abs(leftSum[k] - rightSum[k]);
        }
        return answer;
    }
}
