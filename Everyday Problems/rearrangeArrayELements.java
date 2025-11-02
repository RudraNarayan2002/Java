//MEDIUM QUESTION
//https://leetcode.com/problems/rearrange-array-elements-by-sign/description/

public class rearrangeArrayELements {
    public static void main(String[] args) {
        int[] nums = {3,1,-2,-5,2,-4};
        rearrangeArray(nums);
    }
    public static void rearrangeArray(int[] nums) {
        int[] ans = new int[nums.length];
        int pj=0, nj=1;
        for(int ele : nums){
            if(ele >= 0){
                ans[pj] = ele;
                pj += 2;
            }else{
                ans[nj] = ele;
                nj += 2;
            }
        }
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
