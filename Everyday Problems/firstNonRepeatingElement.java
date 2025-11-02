import java.util.HashMap;
import java.util.Map;

public class firstNonRepeatingElement {
    public static void main(String[] args) {
          int[] arr = {-1, 2, -1, 3, 2};
          int n = arr.length;
        System.out.println(firstNonRepeating(arr,n));
    }
//    public static int firstNonRepeating(int arr[], int n)
//    {
//        // Complete the function
//        Map<Integer, Integer> map = new HashMap<>();
//        for(int i=0; i<n; i++){
//            if(map.containsKey(arr[i])){
//                map.put(arr[i], map.get(arr[i]) + 1);
//            }else{
//                map.put(arr[i], 1);
//            }
//        }
//        for(int j=0; j<n; j++){
//            if(map.get(arr[j]) == 1) return arr[j];
//        }
//        return -1;
//    }

    //OPTIMIZED CODE:
    public static int firstNonRepeating(int arr[], int n)
    {
        // Complete the function
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i]) + 1);
            }else{
                map.put(arr[i], 1);
            }
        }
        for(int j=0; j<n; j++){
            if(map.get(arr[j]) == 1){
                return arr[j];
            }
        }
        return -1;
    }
}
