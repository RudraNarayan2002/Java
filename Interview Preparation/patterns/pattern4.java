//pattern4:
//        1
//        2 2
//        3 3 3
//        4 4 4 4
//        5 5 5 5 5
//        6 6 6 6 6 6
//Approach:
//
//        There are 4 general rules for solving a pattern-based question :
//
//        We always use nested loops for printing the patterns. For the outer loop, we count the number of lines/rows and loop for them.
//        Next, for the inner loop, we focus on the number of columns and somehow connect them to the rows by forming a logic such that for each row we get the required number of columns to be printed.
//        We print the ‘*’ inside the inner loop.
//        Observe symmetry in the pattern or check if a pattern is a combination of two or more similar patterns or not.
//        In this pattern, we run the outer loop for N times as we have to print N rows, and since we have to print a right-angled triangle/pyramid which must be upright, so the inner
//        loop will run for the row number in each iteration. For eg: 1’s for row 1, 5’s 5 times for row 5, and so on. The only difference between this pattern and pattern 2 is that here we print
//        numbers in each row instead of printing stars.

package patterns;

import java.util.Scanner;

public class pattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your desired number");
        int number = sc.nextInt();
        pattern4(number);
    }
    static void pattern4(int N){
        // This is the outer loop which will loop for the rows.
         for(int i=1; i<=N; i++){
             // This is the inner loop which loops for the columns
             // no. of columns = row number for each line here.
             // Here, we print numbers equal to the row number
             // instead of stars in each row.
             for(int j=0; j<i; j++){
                 System.out.print(i+" ");
             }
             // As soon as numbers for each iteration are printed, we move to the
             // next row and give a line break otherwise all numbers
             // would get printed in 1 line.
             System.out.println();
         }
    }
}
