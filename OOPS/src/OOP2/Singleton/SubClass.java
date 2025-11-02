package OOP2.Singleton;

import OOP4.Access.A;

public class SubClass extends A {
    public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        A sc = new A(30, "Narayan");
        //int n = sc.num;
    }
}

class SubSubClass extends SubClass{
    public SubSubClass(int num, String name) {
        super(num, name);
    }
    public static void main(String[] args) {
        SubSubClass sc = new SubSubClass(30, "Narayan");
        int n = sc.num;
    }
}

class SubClass2 extends A{
    public SubClass2(int num, String name) {
        super(num, name);
    }
    public static void main(String[] args) {
        SubClass2 sc = new SubClass2(30, "Narayan");
        //int n = sc.num;
    }
}
