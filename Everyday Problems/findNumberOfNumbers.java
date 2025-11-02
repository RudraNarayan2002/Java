import java.util.ArrayList;

public class findNumberOfNumbers {
    public static void main(String[] args) {
       int[] arr = {11,12,13,14,21,111};
       int n = arr.length;
       int k = 1;
        System.out.println(num(arr,n,k));
    }
    public static int num(int a[], int n, int k)
    {
        //Your code here
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<n; i++){
            int ele = a[i];
            int count = 0;
            while(ele != 0){
                int digit = ele%10;
                if(digit == k) count++;
                ele /= 10;
            }
            list.add(count);
        }
        int sum = 0;
        for(int i=0; i<list.size(); i++){
            sum += list.get(i);
        }
        return sum;
    }
}
