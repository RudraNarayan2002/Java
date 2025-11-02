import java.util.ArrayList;
//https://practice.geeksforgeeks.org/problems/largest-product/1?page=2&category[]=Arrays&sortBy=difficulty

public class largestProductInArray {
    public static void main(String[] args) {
       int[] array = {1,2,3,4};
       int n = array.length;
       int k = 2;
        System.out.println(findMaxProduct(array, n, k));
    }
    public static long findMaxProduct(int A[], int n, int k)
    {
        // Your code here
        long maxProd = -1;
        for(int i=0; i<=n-k; i++){
            long prod = 1;
            for(int j=i; j<i+k; j++){
                prod = prod *A[j];
            }
            maxProd = Math.max(maxProd, prod);
        }
        return maxProd;
    }
}
