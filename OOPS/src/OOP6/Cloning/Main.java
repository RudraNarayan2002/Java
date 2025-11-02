package OOP6.Cloning;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human rudra = new Human(20, "rudra narayan");
       // Human twin = new Human(rudra);

        Human twin = (Human)rudra.clone();
        System.out.println(twin.age + " " + twin.name);
        System.out.println(Arrays.toString(twin.arr));

        twin.arr[0] = 100;
        System.out.println(Arrays.toString(twin.arr));
        System.out.println(Arrays.toString(rudra.arr));
    }
}
