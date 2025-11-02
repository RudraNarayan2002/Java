import java.util.ArrayList;

public class sumOfMaxDigits {
    public static void main(String[] args) {
        int [] arr = {252, 255, 263, 163, 222};
        System.out.println(res(arr));
    }

    public static int res(int[] arr){
        int n = arr.length;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            int max = 0;
            int temp = arr[i];
            while(temp > 0){
                int rem = temp%10;
                max = Math.max(max,rem);
                temp /= 10;
            }
            list.add(max);
//            max = 0;
        }
        int sum = 0;
        for(int num : list){
            sum += num;
        }
        return sum;
    }
}
