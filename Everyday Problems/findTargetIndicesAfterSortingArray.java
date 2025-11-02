import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class findTargetIndicesAfterSortingArray {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 2, 3};
        int target = 2;
        ArrayList<Integer> list = new ArrayList<Integer>();
        Arrays.sort(nums);
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target > nums[mid])
                start = mid + 1;
            else if (target < nums[mid])
                end = mid - 1;
            else
                list.add(mid);
        }
        System.out.println(list);
    }

}
