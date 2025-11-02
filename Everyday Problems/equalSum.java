//TCS PREVIOUS YEAR QUESTION:
//https://practice.geeksforgeeks.org/problems/equal-sum0810/1

public class equalSum {
    public static void main(String[] args) {
          int arr[] = {1, 2, 3, 3};
          int n = arr.length;
        System.out.println(equilibrium(arr, n));
    }
    public static String equilibrium(int arr[], int n) {
        // code here
        int totalSum = 0, leftSum = 0, rightSum;
        boolean flag = false;
        for(int i=0; i<n; i++){
            totalSum += arr[i];
        }
        rightSum = totalSum;
        for(int i=0; i<n; i++){
            rightSum -= arr[i];
            if(leftSum == rightSum){
                flag = true;
                break;
            }
            leftSum += arr[i];
        }
        if(flag == true) return "YES";
        else return "NO";
    }

//TO RETURN INDEX
//    public static int findEquilibriumIdx(int nums[], int n) {
//        int totalSum = 0;
//        for (int i = 0; i < n; i++) {
//            totalSum += nums[i];
//        }
//        int leftSum = 0, rightSum = totalSum;
//        for (int i = 0; i < n; i++) {
//            rightSum -= nums[i];
//            if (leftSum == rightSum) {
//                return i;
//            }
//            leftSum += nums[i];
//        }
//        return -1;
//    }
}
