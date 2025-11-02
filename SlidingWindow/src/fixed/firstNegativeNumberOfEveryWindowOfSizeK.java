package fixed;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class firstNegativeNumberOfEveryWindowOfSizeK {
    public static void main(String[] args) {
        int [] arr = {-1, -2, -3, 1, 2, 3, -4, 5, 6};
        int k = 3;
        System.out.println(firstNegative(arr,k));
    }
    public static List<Integer> firstNegative(int[] arr, int k) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        int i = 0 , j = 0;
        while(j < arr.length) {
            if(arr[j] < 0) {
                queue.add(arr[j]);
            }
            if(j-i+1 < k) {
                j++;
            }
            else if(j-i+1 == k) {
                if(queue.size() == 0)
                    ans.add(0);
                else {
                    ans.add(queue.peek());
                    if(arr[i] == queue.peek()) {
                        queue.remove();
                    }
                }
                i++;
                j++;
            }
        }
        return ans;
    }
}
