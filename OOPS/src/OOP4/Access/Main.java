package OOP4.Access;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        A obj = new A(25, "Rudra");

        // need to do a few things
        // 1.Access the data members
        // 2.Modify the data members

//        ArrayList<Integer> list = new ArrayList<>();
//        list.DEFAULT_CAPACITY; // since it is a private member it cannot be accessed
        obj.getNum();
        int n = obj.num;
        /* In class A, if num is declared public, then it can be accessed outside the package also.
        * for example consider in package OOP2 --> Singleton --> Main: we are able to acces num since it is declared
        * public in class A.*/

        /*But if we use default access modifier, then it restricts us to access in different pacakage.Hence we can
        * access num only in OOP4 --> Access pacakage only.
        * [The same goes for 'protected' access modifier also.]*/

    }
}
