//GFG PROBLEM
//https://practice.geeksforgeeks.org/problems/perfect-arrays4645/1?page=1&category[]=Arrays&sortBy=difficulty
public class perfectArrays {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 2, 1};
        System.out.println(IsPerfect(a, a.length));
    }
    public static boolean IsPerfect(int a[], int n)
    {
        int newArr[] = new int[a.length];
        int j = n-1;
        for(int i=0; i<n; i++){
            newArr[i] = a[j];
            j--;
        }
        int k = 0;
        for(int i=0; i<n; i++){
            if(newArr[i] == a[k]){
                k++;
                continue;
            }else{
                return false;
            }
        }
        return true;
    }
}
