public class fibonacciSeries {
    public static void main(String[] args) {
        int n = 8;
        int num1 = 0,num2 = 1,counter = 0;
        while(counter < n){
            System.out.print(num1+" ");
            int num3 = num1+num2;
            num1 = num2;
            num2 = num3;
            counter++;
        }
    }
}
