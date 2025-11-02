import java.util.Scanner;

public class A1Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size and elements of the array");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(BSR(arr, 5,0, arr.length));
    }

    static int BSR(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }
        int m = s + (e - s) / 2;
        if (arr[m] == target) {
            return m;
        }
        if (arr[target] > arr[m]) {
           return BSR(arr, target, m + 1, e);
        }
        if (arr[target] < arr[m]){
           return   BSR(arr, target, s, m - 1);
        }
        return m;
    }
}
