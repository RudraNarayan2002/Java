import java.util.Arrays;

public class noOfEvenOddbit {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(evenOddBit(17)));

    }
    public static int[] evenOddBit(int n) {
        int[] bin = decTobin(n);
        int[] ans = new int[2];
        for(int i=0; i< bin.length;i++){
            if(i%2 == 0 && bin[i] == 1)
                ans[0]++;
            else if(i%2 !=0 && bin[i] == 1)
                ans[1]++;
        }
        return ans;
    }
    private static int[] decTobin(int n){
        int[] ans = new int[n];
        int i=0;
        while(n > 0){
            ans[i++] = n%2;
            n = n/2;
        }
        return ans;
    }
}
