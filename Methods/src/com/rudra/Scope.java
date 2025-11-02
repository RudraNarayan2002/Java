package com.rudra;

public class Scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        String name = "Rudra";
        //System.out.println(marks);// already initialised outside the block in the same method, hence you cannot initialise again
        //Block Scope
        {
            //int a = 45;//cannot be initialised again.
            a = 45;//reassign the original ref variable to some other value.
            System.out.println(a);
            int c = 34;
            name = "Sahil";
            System.out.println(name);
            //values initialised in this block, will remain in block.
        }
        System.out.println(a);
        System.out.println(name);
        //System.out.println(c); //cannot use outside the block

        //scope in for loops
        for (int i = 0; i < 4; i++){
            System.out.println(i);
            int num = 80;
            a = 60000;
        }
        System.out.println(a);
    }

    static  void random(int marks){
        int num = 67;
        System.out.println(num);
        System.out.println(marks);
    }
}
