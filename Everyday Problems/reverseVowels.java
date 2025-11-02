//https://practice.geeksforgeeks.org/problems/reversing-the-vowels5304/1?page=1&category[]=Strings&sortBy=difficulty

public class reverseVowels {
    public static void main(String[] args) {
       String str = "practice";
       System.out.println(modify(str));
    }
    public static String modify(String s){
        String name="";
        String add="";
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)=='a' || s.charAt(i)=='e'|| s.charAt(i)=='i'||s.charAt(i)=='o' ||s.charAt(i)=='u')
                name+=s.charAt(i);
        }
        int inc=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e'|| s.charAt(i)=='i'||s.charAt(i)=='o' ||s.charAt(i)=='u'){
                add+=name.charAt(inc);
                inc++;
            }else{
                add+=s.charAt(i);
            }
        }
        return add;
    }
}
