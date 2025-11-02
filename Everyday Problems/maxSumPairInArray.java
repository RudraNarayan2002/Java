public class maxSumPairInArray {
    public static void main(String[] args) {
        int[] arr = {51,71,17,24,42};
        System.out.println(maxSum(arr));
    }
    public static int maxSum(int[] nums) {
        int n = nums.length;
        int best = -1;
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(go(nums[i]) == go(nums[j])){
                    best = Math.max(best, nums[i] + nums[j]);
                }
            }
        }
        return best;
    }
    public static int go(int x){
        int high = 0;
        while(x > 0){
            high = Math.max(high, x%10);
            x /= 10;
        }
        return high;
    }
}
