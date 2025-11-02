//https://practice.geeksforgeeks.org/problems/first-and-last-occurrences-of-x2041/1?page=9&category[]=Arrays&sortBy=difficulty


import java.util.ArrayList;
public class findFirstAndLastIndex {
    public static void main(String[] args) {
        int arr[] = { 1, 3, 3, 4 };
        int n = arr.length;
        int x = 3;
        System.out.println(firstAndLast(arr,n,x));
    }
    public static ArrayList<Integer> firstAndLast(int arr[], int n, int x){
        // Code here
        ArrayList<Integer> list = new ArrayList<Integer>();
        int f = 0, l = 0;
        for(int i=0; i<n; i++){
            if(arr[i] == x){
                list.add(i);
                break;
            }else if(i == n-1) {
                if(arr[i] == x) list.add(i);
                else list.add(-1);
            }
        }
        for(int i=n-1; i>=0; i--){
            if(arr[i] == x){
                list.add(i);
                break;
            }
        }
        return list;
    }
}
