public class primeNoBetweenRange {
    public static void main(String[] args) {
        int n1 = 1,n2 = 10;
        for(int i=n1; i<=n2; i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
    public static boolean isPrime(int num){
        if(num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }

}
