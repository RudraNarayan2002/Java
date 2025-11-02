import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class threeSum {
    public static void main(String[] args) {
       int[] arr = {-1,0,1,2,-1,-4};
       List<List<Integer>> ans;
       ans = threeSum(arr);
       for(int i=0; i<ans.size(); i++){
           System.out.println(ans.get(i));
       }
    }
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new LinkedList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=0; i<n;i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int j = i+1;
            int k = n-1;
            while(j<k){
                int sum = nums[i]+nums[j]+nums[k];
                if(sum < 0){
                    j++;
                }else if(sum > 0){
                    k--;
                }else{
                    List<Integer> list1 = new LinkedList<>();
                    list1.add(nums[i]);
                    list1.add(nums[j]);
                    list1.add(nums[k]);
                    list.add(list1);
                    j++;
                    k--;
                    while(j<k && nums[j] == nums[j-1]) j++;
                    while(j<k && nums[k] == nums[k+1]) k--;

                }
            }
        }
        return list;
    }
}
