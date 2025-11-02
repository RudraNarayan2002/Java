import java.util.Arrays;

public class separateEvenOdd {
    public static void main(String[] args) {
        int[] arrr = {1,2,3,4,5,6,7,8};
        int j = -1, temp;
        for (int i = 0; i < arrr.length; i++) {
            if (arrr[i] % 2 == 0){
                j++;
                temp = arrr[i];
                arrr[i] = arrr[j];
                arrr[j] = temp;
            }
        }

        System.out.print(Arrays.toString(arrr));
    }
}
