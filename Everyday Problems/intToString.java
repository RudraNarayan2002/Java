public class intToString {
    public static void main(String[] args) {
        int n = 1234567;
        int rem;
        int arr[] = new int[100];
        int i = 0;
        String exp = "";
        while(n>0){
            rem = n % 10;
            arr[i++] = rem;
            n = n / 10;
        }
        for(i=i-1; i>=0; i--){
            exp += arr[i];
        }
        System.out.println(exp);
    }
}
