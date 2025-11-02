package OOP5.AbstractDemo;

public abstract class Parent {
    int age;
    final int VALUE;

    public Parent(int age) {
        this.age = age;
        VALUE = 23456789;
    }

    /*Can we create abstract static methods?
    * Ans-->
    * 1) DO static methods overriden?-No
    * 2)But abstract methods needs to be overriden.
    * So we cannot create abstract static methods.*/

    //But we can create static methods in abstract classes.:
    static void hello(){
        System.out.println("Hey");
    }

    void normal(){
        System.out.println("This is a normal method.");
    }

//    abstract void Parent(); // Abstract constructors are not allowed.
    abstract void carrer ();
    abstract void partner ();
}
