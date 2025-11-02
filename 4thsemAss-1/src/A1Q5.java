import java.util.Arrays;

public class A1Q5 {
    public static void main(String[] args) {
           int[] arr = {1, 2, 3, 4, 5};
           Num(arr, 2);
           System.out.println(Arrays.toString(arr));
    }

    static void Num(int[] arr, int k){
        for (int i = 0; i <= k ; i++) {
            rotation(arr);
        }
    }

    static void rotation(int[] arr){
        int temp = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i+1];
        }
        arr[arr.length -1] = temp;
    }
}
