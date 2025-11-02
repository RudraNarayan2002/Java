package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CLL list = new CLL();
        list.isert(23);
        list.isert(3);
        list.isert(19);
        list.isert(75);
        list.display();

        list.delete(19);
        list.display();
    }
}
