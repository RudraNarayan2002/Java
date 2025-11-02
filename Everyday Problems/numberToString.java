import java.util.HashMap;

public class numberToString {
    public static void main(String[] args) {
        int n = 1234;
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1,"One");
        map.put(2,"Two");
        map.put(3,"Three");
        map.put(4,"Four");
        map.put(5,"Five");
        map.put(6,"Six");
        map.put(7,"Seven");
        map.put(8,"Eight");
        map.put(9,"Nine");
        map.put(0,"Zero");
        String res = "";
        while(n > 0){
            int temp = n%10;
            res = map.get(temp) + res;
            n /= 10;
        }
        System.out.println(res);
    }
}
