import java.util.Arrays;

public class A1Q8{
    public static void main(String[] args) {
        int[] arr = {8, -1, 6, 1, 9, 3, 2, 7, 4, -1};
        indexArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void indexArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            while ( arr[i] != -1 && arr[i] != i ) {
                int temp = arr[i];
                arr[i] = arr[temp];
                arr[temp] = temp;
            }
        }
    }
}