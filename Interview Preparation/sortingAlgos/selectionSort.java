package sortingAlgos;

public class selectionSort {
    public static void selectionSortAlgorithm(int[] arr, int n){
        for (int i = 0; i < n-1; i++) {
            int indexOfMinimumElement = i;
            for (int j = i+1; j < n; j++) {
                if(arr[j] < arr[indexOfMinimumElement]) indexOfMinimumElement = j;
            }
            //swap
            int temp = arr[indexOfMinimumElement];
            arr[indexOfMinimumElement] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
               int[] arr = {13,46,24, 52,20,9};
               int n = arr.length;
        System.out.println("Array before selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        selectionSortAlgorithm(arr, n);
        System.out.println("After selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
