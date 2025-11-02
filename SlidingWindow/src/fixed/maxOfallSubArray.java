package fixed;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class maxOfallSubArray {
    public static void main(String[] args) {
        int [] arr = {1, 3, 1, 2, 0, 5};
        int k = 3;
        System.out.println(maxNum(arr, k));
    }
    public static List<Integer> maxNum(int[] arr, int k){
        int n = arr.length;
        List<Integer> ans = new ArrayList<>();
        Deque<Integer> queue = new LinkedList<>();
        int i = 0, j = 0;
        while(j < n){
            while(queue.size() > 0 && queue.peekLast() < arr[j]){
                queue.pollLast();
            }
            queue.add(arr[j]);
            if(j-i+1 < k){
                j++;
            } else if (j-i+1 == k) {
                ans.add(queue.peek());

                if(arr[i] == queue.peek()){
                    queue.poll();
                }
                i++;
                j++;
            }
        }
        return ans;
    }
}
