package OOP7.Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();
        list2.add(34);
        list2.add(23);
        list2.add(17);
        list2.add(76);

        System.out.println(list2);

        List<Integer> vector = new Vector<>();
        vector.add(44);
        vector.add(34);
        vector.add(89);
        vector.add(36);

        System.out.println(vector);
    }
}
