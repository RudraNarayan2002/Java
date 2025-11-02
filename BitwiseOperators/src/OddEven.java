public class OddEven {
    public static void main(String[] args) {
        int n = 67;
        System.out.println(isOdd(n));
    }
    public static boolean isOdd(int num){
        return (num & 1) == 1;
    }
}
