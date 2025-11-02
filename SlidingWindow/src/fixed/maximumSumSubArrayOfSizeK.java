package fixed;

import java.util.ArrayList;

public class maximumSumSubArrayOfSizeK {
    public static void main(String[] args) {
        ArrayList<Integer> list =  new ArrayList<>();
        list.add(100);
        list.add(200);
        list.add(300);
        list.add(400);
        System.out.println(maximumSumSubarray(4, list, list.size()));
    }
    static long maximumSumSubarray(int K, ArrayList<Integer> Arr, int N){
        // code here
        int i = 0;
        int j = 0;
        long sum = 0;
        long max = Integer.MIN_VALUE;
        while(j < N){
            sum = sum + Arr.get(j);
            if(j-i+1 < K){
                j++;
            }else if(j-i+1 == K){
                max = Math.max(max, sum);
                sum = sum - Arr.get(i);
                i++;
                j++;
            }
        }
        return max;
    }
}
