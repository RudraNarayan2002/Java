import java.util.*;
class Student{
    String name;
    int age;
    int mark;
    Student(String name, int age, int mark){
        this.name = name;
        this.age = age;
        this.mark = mark;
    }
}
public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student("Ram", 20, 88);
        Student s2 = new Student("Rakesh", 19, 83);
        Student s3 = new Student("Raju", 20, 90);
        LinkedList<Student> students = new LinkedList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        for (Student s: students) {
            System.out.println(s.name+ " "+s.age+ " "+s.mark);
        }
        System.out.println("Enter student name");
        String name = sc.next();
        System.out.println("Enter student age");
        int age = sc.nextInt();
        System.out.println("Enter student mark");
        int mark = sc.nextInt();
        Student s4 = new Student(name, age, mark);
        boolean b = false;
        for (Student s: students) {
            if(s.name.equals(s4.name) && s.age == s4.age && s.mark == s4.mark){
                b = true;
            }
            if(b){
                System.out.println("List contains the student");
                break;
            }else{
                System.out.println("List does not contains the student");
                break;
            }
        }
        System.out.println("Enter an index position to remove: ");
        int index = sc.nextInt();
        System.out.println("Deleted student " + index);
        students.remove(index);
        System.out.println("Number of object in the list : " + students.size());
    }
}
