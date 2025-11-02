import java.util.Arrays;
import java.util.HashMap;

public class twoSum {
    public static void main(String[] args) {
        int [] nums = {2,7,11,15};
        int t = 9;
        System.out.println(Arrays.toString(twoSum(nums, t)));
    }
    public static int[] twoSum(int[] nums, int target) {
        //Brute Force:
        // ArrayList<Integer> list = new ArrayList<Integer>();
        // for(int i=0; i<nums.length; i++){
        //     for(int j=i+1; j<nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             list.add(i);
        //             list.add(j);
        //         }
        //     }
        // }
        // int[] arr = new int[2];
        // for(int k=0; k<arr.length; k++){
        //     arr[k] = list.get(k);
        // }
        // return arr;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int ele = target-nums[i];
            if(map.containsKey(ele)){
                return new int[] {map.get(ele), i};
            }else
                map.put(nums[i], i);
        }
        return new int[] {};
    }
}
