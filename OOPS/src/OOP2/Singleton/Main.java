package OOP2.Singleton;

import OOP4.Access.A;

public class Main {
    public static void main(String[] args) {
        Singleton obj = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
       // all 2 objects are pointing to just one object
        A a = new A(26, "Rudra");
       // int n = a.num;
    }
}
