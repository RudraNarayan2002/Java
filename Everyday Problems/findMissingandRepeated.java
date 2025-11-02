import java.util.Arrays;

public class findMissingandRepeated {
    public static void main(String[] args) {
       int[] ar = {1,2,4,4,5};
       int[] ans = findMissingRepeatingNumbers(ar);
        System.out.println(Arrays.toString(ans));
    }

    //TC: O(N^2)
//    public static int[] findMissingRepeatingNumbers(int []a) {
//        // Write your code here
//        int missing = -1;
//        int repeat = -1;
//        for(int i=1; i<a.length; i++){
//            int count = 0;
//            for(int j=0; j<a.length-1; j++){
//                if(a[j] == i) count++;
//            }
//            if(count == 2) repeat = i;
//            else if(count == 0) missing = i;
//            if(repeat != -1 && missing != -1) break;
//        }
//        int[] arrr = new int[2];
//        arrr[0] = repeat;
//        arrr[1] = missing;
//        return arrr;
//    }

  //TC : O(2N)
    public static int[] findMissingRepeatingNumbers(int []a) {
        // Write your code here
        int n = a.length;
        int[] arr = new int[n+1];
        int[] arr1 = new int[2];
        for(int i=0; i<n; i++){
            arr[a[i]]++;
        }
        int repeating = -1, missing = -1;
        for(int i=1; i<=n; i++){
            if(arr[i] == 2) repeating = i;
            else if(arr[i] == 0) missing = i;

            if(repeating != -1 && missing != -1){
                break;
            }
        }
        arr1[0] = repeating;
        arr1[1] = missing;
        return arr1;
    }
}
