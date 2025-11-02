//https://practice.geeksforgeeks.org/problems/java-arrays-set-11354/1?page=2&category[]=Arrays&sortBy=difficulty

public class avgInArray {
    public static void main(String[] args) {
       int[] arr = {1,2,3,4,5};
       int n = arr.length;
        System.out.println(average(arr, n));
    }
    public static String average(int A[], int N)
    {
        float sum = 0.0f;
        for(int i=0; i<N; i++){
            sum += A[i];
        }
        float avg = sum / N;
        String avg1 = String.format("%.2f", avg);
        return avg1;
    }
}
