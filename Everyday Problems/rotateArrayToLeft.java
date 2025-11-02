//TCS PREVIOUS YEAR QUESTION
//https://practice.geeksforgeeks.org/problems/rotate-array-by-n-elements-1587115621/1

public class rotateArrayToLeft {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7,8};
        rotateArr(nums, 3, nums.length);
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i] + " ");
        }
    }
    //Function to rotate an array by d elements in counter-clockwise direction.
    static void rotateArr(int arr[], int d, int n)
    {
        // add your code here
        d = d % n;
        reverse(arr, 0, d-1);
        reverse(arr, d, n-1);
        reverse(arr, 0, n-1);
    }
    static void reverse(int[] arr, int start, int end){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
