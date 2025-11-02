package variable;

public class largestSubarrayOfSumK {
    public static void main(String[] args) {
        int [] nums = {4, 1, 1, 2,3, 5};
//        int [] nums = {-5,8,-14,2,4,12};
        int k = 5;
        System.out.println(largestSubarray(nums, k));
    }
    public static int largestSubarray(int[] arr, int k){
        int i=0, j=0;
        int sum = 0;
        int max = 0;
        while(j < arr.length){
            sum = sum + arr[j];
            if(sum < k){
                j++;
            } else if (sum == k) {
                max = Math.max(max, j-i+1);
                j++;
            }else if(sum > k){
                while(sum > k){
                    sum -= arr[i];
                    i++;
                }if(sum == k){
                    max = Math.max(j-i+1, max);
                }
                j++;
            }
        }
        return max;
    }
}
