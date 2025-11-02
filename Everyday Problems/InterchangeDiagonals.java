import java.util.Scanner;
public class InterchangeDiagonals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, j,a;
        System.out.println("Enter Rows and Columns of the matrix: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int[][] arr = new int[100][100];
        System.out.println("Enter array elements: ");
        for(i = 0; i < x; i++){
            for(j = 0; j < y; j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("Array elements are: ");
        for(i = 0; i < x; i++){
            for(j = 0; j < y; j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
        for(i = 0; i < x; i++){
            a = arr[i][i];
            arr[i][i] = arr[i][x-i-1];
            arr[i][x-i-1] = a;
        }
        System.out.println("After interchanging the diagonals, the matrix is: ");
        for(i = 0; i < x; i++){
            for(j = 0; j < y; j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}
