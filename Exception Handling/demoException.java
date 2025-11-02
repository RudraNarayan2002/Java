import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class demoException {
    public static void main(String[] args) {
        int i, j, m, k=0;
        i = 8;
        j = 0;
        int[] a = new int[4];
//        try{
//            k = i/j;
//        }catch(ArithmeticException e){
////            System.out.println(e);
//            System.out.println("Cannot divide by Zero!" + e);
//        }
//        System.out.println(k);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try{
//            for (int l = 0; l <= 4; l++) {
//                a[l] = l+1;
//            }
//            for (int val: a) {
//                System.out.println(val);
//            }
            System.out.println("Enter a number");
            m = Integer.parseInt(br.readLine());
            k = i/m;
            System.out.println("Output is: " + k);
            System.out.println("BYE");
        }
        catch(IOException e){
            System.out.println("Some IO Error");
        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide by Zero!" + e);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Maximum number of values is 4!");
        }
        catch(Exception e){
            System.out.println("Unknown Exception");
        }
        finally {
            System.out.println("BYE");
        }
        System.out.println(k);
    }
}
