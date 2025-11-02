//TCS PREVIOUS YEAR QUESTION
//https://practice.geeksforgeeks.org/problems/array-subset-of-another-array2317/1

import java.util.HashMap;
public class isSubsetOfArray {
    public static void main(String[] args) {
        long a1[] = {1, 2, 3, 4, 4, 5, 6};
        long m = a1.length;
        long a2[] = {1, 2, 4};
        long n = a2.length;
        System.out.println(isSubset(a1,a2,m,n));
    }
    public static String isSubset(long[] arr1, long[] arr2, long m, long n){
        HashMap<Long, Integer> map = new HashMap<>();
        for(int i=0; i<m; i++){
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
        }
        for (int i = 0; i < n; i++) {
            if(map.getOrDefault(arr2[i], 0) > 0){
                map.put(arr2[i], map.get(arr1[i])-1);
            }else{
                return "No";
            }
        }
        return "Yes";
    }
}
