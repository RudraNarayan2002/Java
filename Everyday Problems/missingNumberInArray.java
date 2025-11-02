//https://leetcode.com/problems/missing-number/

public class missingNumberInArray {
    public static void main(String[] args) {
         int arr[] = {0,1};
        System.out.println(missingNumber(arr, arr.length));
    }
    public static int missingNumber(int array[], int n) {
        // Your Code Here
        int sum1, sum2=0;
        sum1 = ((n) * (n+1))/2;
        for(int i=0; i<n; i++){
            sum2 += array[i];
        }
        return (int)(sum1-sum2);

    }
}
