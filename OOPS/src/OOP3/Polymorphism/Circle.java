package OOP3.Polymorphism;

public class Circle extends Shape{
    // this will run object of circle is created
    // hence it is overriding the parent method
    @Override // this is called annotation
    void area(){
        System.out.println("Area is pie * r * r");
    }
}
