package OOP1;

public class WrapperExample {
    public static void main(String[] args) {
//        int a = 10;
//        int b = 20;
//
//        Integer num = 35;

        Integer c = 50;
        Integer d = 60;

        swap(c, d);
        System.out.println(c + " " + d);

//        this will give error since final keyword is used
//        final int rex = 2;
//        rex = 4;
        final A rudra = new A("Rudra Narayan");
        rudra.name = "Other Name";

        A obj = new A("jnskcsceue");
        System.out.println(obj);

//        for (int i = 0; i < 100000000; i++) {
//            obj = new A("Random name");
//        }

        //when a non primitive is final you cannot reassign it
       // rudra = new A("new object");
    }

    static void swap(Integer c, Integer d) {
        Integer temp = c;
        c = d;
        d = temp;
    }

}
class A{
    final int num = 10;
    String name;

    public A(String name){
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object is destroyed");
    }
}