package OOP6.Generics.Comparison;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Student rudra = new Student(01, 89.23f);
        Student rahul = new Student(12, 99.34f);
        Student arpit = new Student(9, 97.34f);
        Student karan = new Student(56, 59.34f);
        Student sachin = new Student(4, 78.34f);

        Student[] list = {rudra, rahul, arpit, karan, sachin};

        System.out.println(Arrays.toString(list));
//        Arrays.sort(list, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return -(int)(o1.marks - o2.marks);
//            }
//        });

        //Using lambda expression:
        Arrays.sort(list, (o1, o2) -> -(int)(o1.marks - o2.marks));
        System.out.println(Arrays.toString(list));

//        if(rudra.compareTo(rahul) < 0){
//            System.out.println(rudra.compareTo(rahul));
//            System.out.println("Rahul has more marks");
//        }
    }
}
