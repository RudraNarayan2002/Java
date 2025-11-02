public class numberOf1bits {
    public static void main(String[] args) {
        System.out.println(hammingWeight(2));
    }
    // you need to treat n as an unsigned value
    public static int hammingWeight(int n) {
        //Approach 1:
        // int count = 0, mask = 1;
        // for(int i=0; i<32; i++){
        //     if((n & mask) != 0) count++;
        //     mask = mask << 1;
        // }
        // return count;

        //Approach 2:
        // int count = 0;
        // while(n != 0){
        //     n = n & (n-1);
        //     count++;
        // }
        // return count;

        //Recursive way for approach 2:
        if(n == 0) return 0;
        if(n == 1) return 1;
        return hammingWeight(n&(n-1)) + 1;
    }
}
