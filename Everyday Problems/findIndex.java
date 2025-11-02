//https://practice.geeksforgeeks.org/problems/find-index4752/1?page=1&category[]=Arrays&sortBy=difficulty

import java.util.ArrayList;
import java.util.Arrays;

public class findIndex {
    public static void main(String[] args) {
        int a[] = {23, 29, 30, 21, 16, 10, 29, 27, 19, 12, 30, 20, 10, 27, 30, 24, 20, 27, 22, 16, 27, 24, 24, 11, 12, 29};
        System.out.println(Arrays.toString(findIndex(a, a.length, 229)));
    }
    static int[] findIndex(int a[], int N, int key)
    {
        // int newArr[] = new int[a.length];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<N; i++){
            if(a[i] == key){
                list.add(i);
                break;
            }
        }
        for(int j=N-1; j>=0; j--){
            if(a[j] == key){
                list.add(j);
                break;
            }
        }
        if(list.isEmpty()){
            list.add(-1);
            list.add(-1);
        }
        int [] newArr = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            newArr[i] = list.get(i);
        }
        return newArr;
    }
}
