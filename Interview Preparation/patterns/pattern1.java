//pattern 1:
//        * * * * * *
//        * * * * * *
//        * * * * * *
//        * * * * * *
//        * * * * * *
//        * * * * * *
//Approach:
//   There are 4 general rules for solving a pattern-based question:
//   We always use nested loops for printing the patterns. For the outer loop, we count the number of lines/rows and loop for them.
//   Next, for the inner loop, we focus on the number of columns and somehow connect them to the rows by forming a logic such that for each
//   row we get the required number of columns to be printed.
//   We print the ‘*’ inside the inner loop.
//   Observe symmetry in the pattern or check if a pattern is a combination of two or more similar patterns.
//   In this particular problem, we run the outer loop for N times since we have N rows to be printed, the inner loop also runs for N times as we have to print N
//   stars in each row. This way we get a rectangular star pattern (square) with an equal number of rows and columns.

package patterns;

import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your desired number");
        int number = sc.nextInt();
        // This is the outer loop which will loop for the rows.
        for(int i=0; i<number; i++){
            // This is the inner loop which here, loops for the columns
            // as we have to print a rectangular pattern.
            for(int j=0; j<number; j++){
                System.out.print("* ");
            }
            // As soon as N stars are printed, we move to the
            // next row and give a line break otherwise all stars
            // would get printed in 1 line.
            System.out.println();
        }
    }
}
