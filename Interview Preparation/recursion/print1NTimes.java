package recursion;

public class print1NTimes {
    public static void main(String[] args) {
        print();
    }
    public static void print(){
        System.out.println('1');
        print();
    }
}
