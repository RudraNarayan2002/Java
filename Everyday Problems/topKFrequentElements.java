//https://leetcode.com/problems/top-k-frequent-elements/

import java.util.*;

public class topKFrequentElements {
    public static void main(String[] args) {
         int[] nums = {1,2};
         int k = 2;
        System.out.println(Arrays.toString(topKFrequent(nums, k)));
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i, map.getOrDefault(i,0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        for(Map.Entry entry : map.entrySet()){
            pq.add(entry);
        }

        int[] output = new int[k];
        for(int i=0; i<k; i++){
            output[i] = pq.poll().getKey();
        }
        return output;
    }



//    public static int[] topKFrequent(int[] nums, int k) {
//        ArrayList<Integer> arr = new ArrayList<>();
//        Arrays.sort(nums);
//        int count = 0;
//        for(int i=0; i<nums.length; i++){
//            int a = nums[i];
//            for(int j=0; j<nums.length; j++){
//                if(a == nums[j]){
//                    count++;
//                }
//                i = j+1;
//            }
//            if(count >= 1){
//                arr.add(a);
//            }
//        }
//        int[] newarr = new int[arr.size()];
//        for (int i = 0; i < arr.size(); i++){
//            newarr[i] = arr.get(i);
//        }
//        return newarr;
//    }
}
