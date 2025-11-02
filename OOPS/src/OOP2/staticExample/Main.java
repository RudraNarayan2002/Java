package OOP2.staticExample;

public class Main {
    public static void main(String[] args) {
        Human rudra = new Human(20,"Rudra Narayan",20000,false);
        Human aman = new Human(19,"Aman", 20000,true);
        Human arpit = new Human(19,"Arpit", 20000,true);

//        System.out.println(rudra.name);
        System.out.println(Human.population);
        System.out.println(Human.population);
        System.out.println(Human.population);

//        greeting();
        Main funn = new Main();
        funn.fun2();
    }

// this is not dependent on objects
    static void fun(){
       // greeting(); // you cant use this because it requires an instance
        // but the function you are using it in does not depend on instances

        // you cannot access non static stuff without referencing their instances in a static context

        //hence here we are referencing it
        Main obj = new Main();
        obj.greeting();
    }

    void fun2(){
        greeting();
    }
// this is dependent on object
    // we know that something which is not static, belongs to an object
    void greeting() {
        //fun();
        System.out.println("Hello earth");
    }
}
