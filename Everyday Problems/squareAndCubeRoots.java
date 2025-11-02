import java.util.Scanner;
public class squareAndCubeRoots {
    public static void main(String[] args) {
        double x[] = new double[100];
        int y[] = new int[100];
        System.out.println("Enter numbers through 1 to n. (Enter n): ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            x[i] = Math.sqrt(i);
            y[i] = i*i*i;
        }
        System.out.println("Square Roots are: ");
        for (int i = 0; i <= n; i++) {
            System.out.println(x[i]);
            //System.out.println("\n");
        }
        System.out.println("");

        System.out.println("Cube of numbers are: ");
        for (int i = 0; i <= n; i++) {
            System.out.println(y[i]);
           // System.out.println("\n");
        }

    }
}
