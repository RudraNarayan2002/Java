public class minimumDistanceBetweenTwoNumbers {
    public static void main(String[] args) {
      int A[] = {1,2,3,2};
      int n = A.length;
      int x = 1;
      int y = 2;
      System.out.println("Minimum distance between x and y is  = "+minDist(A,n,x,y));
    }
    public static int minDist(int a[], int n, int x, int y) {
        // code here
        int k = -1;
        int b = -1;
        int min = Integer.MAX_VALUE;
        int i=0;
        while(i<n){
            if(a[i] == x){
                k=i;
            }
            if(a[i] == y){
                b = i;
            }
            i++;
            if(k != -1 && b != -1){
                min = Math.min(min,Math.abs(k-b));
            }
        }
        if(k == -1 || b == -1){
            return -1;
        }
        return min;
    }
}
