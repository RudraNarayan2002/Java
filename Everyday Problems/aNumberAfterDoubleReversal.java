//https://leetcode.com/problems/a-number-after-a-double-reversal/

public class aNumberAfterDoubleReversal {
    public static void main(String[] args) {
        int n = 1234;
        System.out.println(isSameAfterReversals(n));
    }
    public static boolean isSameAfterReversals(int num) {
       int temp = num;
       int rev = 0;
        while(temp != 0){
            int l = temp % 10;
            temp = temp/10;
            rev *= 10;
            rev += l;
        }
        int rev2 = 0;
        while(rev!= 0){
            int ll = rev%10;
            rev = rev/10;
            rev2 *= 10;
            rev2 += ll;
        }
        if(rev2 == num){
            return true;
        }
        return false;
    }
}
