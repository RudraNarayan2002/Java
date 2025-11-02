package OOP4.Access;

public class SubClass extends A{
    public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        SubClass sc = new SubClass(30, "Narayan");
        int n = sc.num;

        System.out.println(sc instanceof A);
        System.out.println(sc instanceof SubClass);
        System.out.println(sc instanceof Object);
    }
}
