package com.rudra;

public class Main {

    public static void main(String[] args) {
	// Q: Store 5 roll numbers:
        int rno1 = 22;
        int rno2 = 23;
        int rno3 = 24;
        int rno4 = 25;
        int rno5 = 26;


        //syntax for arrays:
        //datatype[] variable = new datatype[size];
        //store 5 roll numbers:
//        int[] rnos = new int[5];
//        //or directly
//        int[] rnos2 = {22, 23, 24 , 25, 26};

        int[] ros; // declaration of array. ros is getting defined in the stack.
        ros = new int[5]; // initialisation: actually here object is being created in the memory (heap)
//        System.out.println(ros[1]);// prints 0

        String[] arr = new String[4];
        System.out.println(arr[0]); // prints null

    }
}
