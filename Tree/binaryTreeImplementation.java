import java.sql.SQLOutput;
import java.util.*;

public class binaryTreeImplementation {
    static Scanner sc = null;
    public static void main(String[] args) {
      sc = new Scanner(System.in);
      Node root = createTree();
      inOrder(root);
        System.out.println();
      preOrder(root);
        System.out.println();
      postOrder(root);
        System.out.println();
//      System.out.println(heightOfBinaryTree(root));
//      System.out.println(sizeOfBinaryTree(root));
//      System.out.println(maximumNodeValue(root));
      printLevelOrder(root); //O(n)
        System.out.println();
      printLevelOrder2(root);// line by line method
        System.out.println();
        //level order traversal:
        for (int i = 1; i <= heightOfBinaryTree(root); i++) { // O(n^2)
            printCurrentLevel(root, i);
        }
        System.out.println();
        printLeftView(root);
        System.out.println();
        printRightView(root);
        System.out.println();
        System.out.println(Arrays.toString(new ArrayList[]{topView(root)}));
        System.out.println();
        System.out.println(Arrays.toString(new ArrayList[]{bottomView(root)}));
//        convertToDLL(root);
        System.out.println(diameter(root));
//        Node res5 = lowestCommonAncestor(root, 7, 6);
//        System.out.println(res5);
        System.out.println(minTime(root, 2));
    }
    static Node createTree(){
        Node root = null;
        System.out.println("Enter data: ");
        int data = sc.nextInt();
        if(data == -1)
            return null;
        root = new Node(data);

        System.out.println("Enter left for " + data);
        root.left = createTree();

        System.out.println("Enter right for " + data);
        root.right = createTree();

        return root;
    }

    static void inOrder(Node root){
        if (root == null)
            return;
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);

    }

    static void preOrder(Node root){
        if (root == null)
            return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static void postOrder(Node root){
        if(root == null)
            return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    static int heightOfBinaryTree(Node root){
        if (root == null)
            return 0;
        return Math.max(heightOfBinaryTree(root.left), heightOfBinaryTree(root.right)) + 1;
    }

    static int sizeOfBinaryTree(Node root){
        if (root == null)
            return 0;
        return sizeOfBinaryTree(root.left) + sizeOfBinaryTree(root.right) + 1;
    }

    static int maximumNodeValue(Node root){
        if (root == null)
            return Integer.MIN_VALUE;
        return Math.max(root.data, Math.max(maximumNodeValue(root.left), maximumNodeValue(root.right)));
    }

    static void printCurrentLevel(Node root, int level){
        if(root == null)
            return;
        if(level == 1){
            System.out.print(root.data + " ");
        } else if (level > 1) {
            printCurrentLevel(root.left, level-1);
            printCurrentLevel(root.right, level-1);
        }
    }

    static void printLevelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node cur = q.poll();
            System.out.print(cur.data + " ");
            if (cur.left != null){
                q.add(cur.left);
            }
            if(cur.right != null){
                q.add(cur.right);
            }
        }
    }

    static void printLevelOrder2(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty()){
            Node cur = q.poll();
            if(cur == null){
                if(q.isEmpty())
                    return;
                q.add(null);
                System.out.println();
                continue;
            }
            System.out.print(cur.data + " ");
            if (cur.left != null){
                q.add(cur.left);
            }
            if(cur.right != null){
                q.add(cur.right);
            }
        }
    }

    static void printLeftView(Node root){
        ArrayList<Node> list = new ArrayList<>();
        printLeftViewUtil(root, list, 0);
        for (Node cur: list) {
            System.out.print(cur.data + " ");
        }
    }

     static void printLeftViewUtil(Node root, ArrayList<Node> list, int level) {
        if (root == null)
            return;

         if(level == list.size())
             list.add(root);

        printLeftViewUtil(root.left, list, level+1);
        printLeftViewUtil(root.right, list, level+1);
    }

    static void printRightView(Node root){
        ArrayList<Node> list = new ArrayList<>();
        printRightViewUtil(root, list, 0);
        for (Node cur: list) {
            System.out.print(cur.data + " ");
        }
    }

    static void printRightViewUtil(Node root, ArrayList<Node> list, int level) {
        if (root == null)
            return;

        if(level == list.size())
            list.add(root);

        printRightViewUtil(root.right, list, level+1);
        printRightViewUtil(root.left, list, level+1);
    }

    static ArrayList<Integer> topView(Node root){
        Queue<Pair> q = new ArrayDeque<>();
        Map<Integer, Integer> map = new TreeMap<>();

        q.add(new Pair(0, root));
        while(!q.isEmpty()){
            Pair cur = q.poll();
            if(!map.containsKey(cur.hd)){
                map.put(cur.hd, cur.node.data);
            }
            if(cur.node.left != null){
                q.add(new Pair(cur.hd-1, cur.node.left));
            }
            if(cur.node.right != null){
                q.add(new Pair(cur.hd+1, cur.node.right));
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            ans.add(entry.getValue());
        }
        return ans;
    }

    static ArrayList<Integer> bottomView(Node root){
        Queue<Pair> q = new ArrayDeque<>();
        Map<Integer, Integer> map = new TreeMap<>();

        q.add(new Pair(0, root));
        while(!q.isEmpty()){
            Pair cur = q.poll();
            map.put(cur.hd, cur.node.data);

            if(cur.node.left != null){
                q.add(new Pair(cur.hd-1, cur.node.left));
            }
            if(cur.node.right != null){
                q.add(new Pair(cur.hd+1, cur.node.right));
            }
        }
        ArrayList<Integer> ans2 = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            ans2.add(entry.getValue());
        }
        return ans2;
    }

    static Node prev = null, head = null;
    static void convertToDLL(Node root){
        if(root == null) return;
        convertToDLL(root.left);
        if(prev == null) head = root;
        else{
            root.left = prev;
            prev.right = root;
        }
        prev = root;
        convertToDLL(root.right);
    }

//    static int ans = 0;
//    static int diameter(Node root){
//        if(root == null) return 0;
//        int lh = diameter(root.left);
//        int rh = diameter(root.right);
//        ans = Math.max(ans, lh+rh);
//        return 1 + Math.max(lh, rh);
//    }

    static int diameter(Node root){
        if(root == null) return 0;
        int dl = diameter(root.left);
        int dr = diameter(root.right);
        int cur = height(root.left) + height(root.right) + 1;
        return Math.max(cur,Math.max(dl,dr));
    }
    static int height(Node root){
        if (root == null) return 0;
        return 1+Math.max(height(root.left), height(root.right));
    }

    static Node lowestCommonAncestor(Node root, int n1, int n2){
        if(root == null) return null;
        if(root.data == n1 || root.data == n2) return root;
        Node left = lowestCommonAncestor(root.left, n1, n2);
        Node right = lowestCommonAncestor(root.right, n1, n2);

        if(left == null) return right;
        if(right == null) return left;

        return root;
    }

    public static int minTime(Node root, int target){
        Depth depth = new Depth(-1);
        burn(root, target, depth);
        return ans3;
    }

    static int ans3 = -1;
    public static int burn(Node root, int target, Depth depth){
        if(root == null) return 0;
        if(root.data == target){
            depth.d = 1;
            return 1;
        }
        Depth ld = new Depth(-1);
        Depth rd = new Depth(-1);

        int lh = burn(root.left, target, ld);
        int rh = burn(root.right, target, rd);

        if(ld.d != -1){
            ans3 = Math.max(ans3, ld.d+1+rh);
            depth.d = ld.d+1;
        }else if (rd.d != -1){
            ans3 = Math.max(ans3, rd.d+1+lh);
            depth.d = rd.d+1;
        }
        return Math.max(lh, rh) + 1;
    }
}

class Node {
    Node left, right;
    int data;

    public Node(int data){
        this.data = data;
    }
}

class Pair{
    int hd;
    Node node;
    public Pair(int hd, Node node){
        this.node = node;
        this.hd = hd;
    }
}

class Depth{
    int d;
    public Depth(int d){
        this.d = d;
    }
}