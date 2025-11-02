//https://leetcode.com/contest/leetcode-weekly-contest-4/problems/integer-replacement/
public class minNoOfstepsToOne {
    public static void main(String[] args) {
       int num = 1234;
        System.out.println(integerReplacement(num));
    }
    public static int integerReplacement(int n1) {
        int steps = 0;
        long n = (long) n1;
        while (n != 1) {
            if(n % 2 == 0) {
                n = n / 2;
            } else {
                long left = (n - 1) / 2;
                if(left == 1 || left % 2 == 0) {
                    n = n - 1;
                } else {
                    n = n + 1;
                }
            }
            steps++;
        }

        return steps;
    }



//    public static int integerReplacement(int n) {
//        int count = 0;
//        if(n % 2 == 0){
//            while(n != 1){
//                n = n/2;
//                count++;
//            }
//        }else if(n % 2 != 0){
//            int temp = n;
//            temp = n + 1;
//            count = 1;
//            while(temp != 1){
//                temp = temp/2;
//                count++;
//            }
//        }
//        return count;
//    }
}
