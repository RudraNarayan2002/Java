//GFG PROBLEM
//https://practice.geeksforgeeks.org/problems/palindromic-array-1587115620/1?page=1&category[]=Arrays&sortBy=difficulty

public class palindromicArray {
    public static void main(String[] args) {
      int a[] = {111,222,35};
      System.out.println(palinArray(a, a.length));
    }
    public static int palinArray(int[] a, int n)
    {
        for(int i=0; i<n; i++){
            int temp = a[i];
            boolean res = isPalindrome(temp);
            if(res){
               continue;
            }else{
                return 0;
            }
        }
        return 1;
    }
    public static boolean isPalindrome(int temp){
        int sum = 0;
        int temp2 = temp;
        int rem;
        while(temp2 != 0){
            rem = temp2%10;
            sum = (sum*10) + rem;
            temp2 /= 10;
        }
        if(sum == temp) return true;
        else return false;
    }
}
