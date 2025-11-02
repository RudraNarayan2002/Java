//https://practice.geeksforgeeks.org/problems/replace-all-0s-with-5/1?page=2&category[]=Arrays&sortBy=difficulty

public class Replaceall0with5 {
    public static void main(String[] args) {
       int num = 1005;
        System.out.println(convertfive(num));
    }
    public static int convertfive(int num) {
        // Your code here
        String str = String.valueOf(num);
        System.out.println(str);
        int p1 = 0;
        String str2 = "";
        while(p1 != str.length()){
            char ch = str.charAt(p1);
            if(ch == '0'){
                str2 += 5;
                p1++;
            }else{
                str2 += ch;
                p1++;
            }
        }
        int n = Integer.parseInt(str2);
        return n;
    }
}
