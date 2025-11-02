package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
       DLL list = new DLL();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.display();
//        list.displayReverse();

        list.insertLast(44);
        list.display();

        list.insert(2, 65);
        list.insert(44, 99);
        list.display();
    }
}
