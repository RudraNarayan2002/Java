//GFG PROBLEM
//https://practice.geeksforgeeks.org/problems/fascinating-number3751/1?page=1&category[]=Arrays&sortBy=difficulty

import java.util.HashSet;

public class fascinatingNumber {
    public static void main(String[] args) {
        System.out.println(fascinating(192));
    }
    public static boolean fascinating(long n) {
        String multi2 = String.valueOf(n*2);
        String multi3 = String.valueOf(n*3);
        String multi1 = multi2.concat(multi3);
        String multi = String.valueOf(n)+multi1;
        HashSet<Character> hs = new HashSet<>();
        for(int i=0; i<multi.length(); i++){
            if(multi.charAt(i) == '0'){
                return false;
            }
            hs.add(multi.charAt(i));
        }
        return (hs.size() == multi.length());
    }
}
