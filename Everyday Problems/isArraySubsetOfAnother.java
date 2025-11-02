import java.util.Arrays;

public class isArraySubsetOfAnother {
    public static void main(String[] args) {
         int [] arr1 = {1,3,4,5,2};
         int [] arr2 = {2,4,3,1,7,5,15};
        System.out.println(isSubset(arr1, arr1.length, arr2, arr2.length));
    }
    public static boolean bSearch(int ele, int arr[], int n){
        int start = 0;
        int end = n-1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == ele) return true;
            else if(arr[mid] < ele) start = mid + 1;
            else end = mid - 1;
        }
        return false;
    }
    public static boolean isSubset(int arr1[], int m, int arr2[], int n){
        if(m > n) return false;
        Arrays.sort(arr2);
        for(int i=0; i<m; i++){
            boolean present = bSearch(arr1[i], arr2, n);
            if(present == false) return false;
        }
        return true;
    }
}
