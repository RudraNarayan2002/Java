package OOP5.AbstractDemo;

public class Son extends Parent{
    public Son(int age) {
        super(age);
//        this.age = age;
    }

    @Override
    void normal() {
        super.normal();
    }

    @Override
    void carrer() {
        System.out.println("I am going to be a doctor");
    }

    @Override
    void partner() {
        System.out.println("I love papper pots");
    }
}
