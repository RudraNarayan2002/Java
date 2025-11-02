package OOP1;

import java.util.Arrays;

public class Introduction {
    public static void main(String[] args) {
        // store 5 roll nos
        int[] numbers = new int[5];

        //store 5 names
        String[] names = new String[5];

        //data of 5 students: {roll no, name, marks}
        int[] rno = new int[5];
        String[] name = new String[5];
        float[] marks = new float[5];

        Student[] students = new Student[5];

        // just declaring
        Student rudra = new Student(55, "Rudra Subudhi", 88);
        Student random = new Student(rudra);
        System.out.println(random.name);


        Student random2 = new Student();
        System.out.println(random2.name);

        Student one = new Student();
        Student two = one;

        one.name = "Some value";
        System.out.println(two.name);

//        rudra.changeName("Shoe Lover");
//         rudra.greeting();
//        rudra.rno = 12;
//        rudra.name = "Rudra Narayan";
        //rudra.marks = 88.8f;

//        System.out.println(rudra.rno);
//        System.out.println(rudra.name);
//        System.out.println(rudra.marks);

    }
}
    //create a class
    // for every single student
    class Student{
        int rno;
        String name ;
        float marks = 90;

        // we need a way to add the values of the above properties object by object

        //we need one word to access every object

        void greeting(){
            System.out.println("Hello my name is "+ name);
        }

        void changeName(String newName){
            name = newName;
        }

        Student(Student other){
            this.name = other.name;
            this.rno = other.rno;
            this.marks = other.marks;
        }
        Student(){
            // this is how you call a constructor from another constructor
            // internally: new Student(22, "default person", 67.0f);
            this (22, "default person", 67.0f);
        }

        //Student arpit = new Student(18, "Arpit", 89.0f);
        //here this will be replaced with arpit
        Student(int roll, String name1, float marks1){
            this.rno = roll;
            this.name = name1;
            this.marks = marks1;
        }

    }


