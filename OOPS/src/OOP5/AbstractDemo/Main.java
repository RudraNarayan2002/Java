package OOP5.AbstractDemo;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(30);
        son.carrer();
        son.normal();

        Daughter daughter = new Daughter(28);
        daughter.carrer();

        Parent.hello();

//        Parent mom = new Parent(); // for abstract classes we cannot create objects. Hence this will give error.
    }
}
