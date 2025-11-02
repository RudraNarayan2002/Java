package OOP3.Inheritance;

public class Main {
    public static void main(String[] args) {
          Box box1 = new Box(4.5, 5.6, 6.8);
//        //Box box2 = new Box(box1);
//
//        System.out.println(box1.l + " " + box1.h + " " + box1.w);
//        //System.out.println(box2.l);

//        BoxWeight box3 = new BoxWeight();
//        BoxWeight box4 = new BoxWeight(2, 3, 4, 8);
//        System.out.println(box3.h + " " + box3.weight);

//        Box box5 = new BoxWeight(2,4,6,9);
//        System.out.println(box5.w);// this gives output as -1.
//        System.out.println(box5.weight); // it gives error because its not actually the type of object that determines
        // what members can be accessed, it depends on the type of reference variable.

        // there are many variables in both parent and child classes
        // you are given access to variables that are in the reference type i.e BoxWeight
        // hence you should have access to weight variable
        // this also means, that the ones you are trying to access should be initialised
        // but here, when the object itself is of type parent class, how will you call the constructor of child class
        // this is why error
//        BoxWeight box6 = new Box(2,3,4);
//        System.out.println(box6);

        //BoxPrice box = new BoxPrice(5,8,9);
       // box1.greeting();
        Box box = new BoxWeight();
        BoxWeight.greeting(); // you can inherit but you can't override.

        /*Static methods can not be overriden because:
        * 1) Overriding depends on objects.
        * 2) But static methods does not depend on objects
        * 3) Hence static methods call the parent class methods.
        * tThis is why in the above call(BoxWeight.greeting()) we see the out put as "Hey! I am in Box class. Greetings"
        * and not as expected - "Hey! I am in BoxWeight class. Greetings"*/
    }
}
