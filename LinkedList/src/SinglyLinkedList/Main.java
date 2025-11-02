package SinglyLinkedList;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LL list = new LL();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertRec(77,2);
        list.display();

//        list.insertLast(99);
//        list.display();
//
//        list.insert(100, 3);
//        list.display();
//
//        System.out.println(list.deleteFirst() + " is deleted from front.");
//        list.display();
//
//        System.out.println(list.deleteLast() + " is deleted from end.");
//        list.display();
//
//        System.out.println(list.delete(2) + " is deleted.");
//        list.display();
    }
}
