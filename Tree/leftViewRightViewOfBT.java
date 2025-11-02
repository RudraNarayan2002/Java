//import java.util.*;
//public class leftViewRightViewOfBT {
//    static Scanner sc = null;
//    public static void main(String[] args) {
//        sc = new Scanner(System.in);
//        Node1 root = createTree();
//    }
//    static Node createTree(){
//        Node root = null;
//        System.out.println("Enter data: ");
//        int info = sc.nextInt();
//        if(info == -1)
//            return null;
//        root = new Node(info);
//
//        System.out.println("Enter left for " + info);
//        root.left = createTree();
//
//        System.out.println("Enter right for " + info);
//        root.right = createTree();
//
//        return root;
//    }
//
//}
//class Node1{
//    Node1 left, right;
//    int info;
//
//    public class Node1(int info){
//        this.info = info;
//    }
//}