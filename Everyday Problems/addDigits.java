public class addDigits {
    public static void main(String[] args) {
        int num = 38;
        System.out.println(sumDigits(num));
    }

    private static int sumDigits(int num) {
        int sum = 0;
        int rem;
        int temp = num;
        while(temp > 0){
            rem = temp % 10;
            sum += rem;
            temp /= 10;
        }
//        return sum;
        if(sum < 10){
            return sum;
        }
        return sumDigits(sum);
    }
}
