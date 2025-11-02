import java.util.*;
public class Q1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(11);
        ar.add(22);
        ar.add(33);
        System.out.println(ar);
        System.out.println("Enter a number u want to search: ");
        int num = in.nextInt();
        System.out.println("Arraylist contains " + num + ":" + ar.contains(num));
        System.out.println("Enter the index from which you want to remove the element: ");
        int i = in.nextInt();
        ar.remove(i);
        System.out.println(ar);
        System.out.println("Arraylist is empty: " + ar.isEmpty());
    }
}
