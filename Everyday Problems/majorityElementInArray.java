import java.util.HashMap;

public class majorityElementInArray {
    public static void main(String[] args) {
        int arr[] = {1,2,4,3,4,4,4,4,4,5};
        System.out.println(majority(arr));
    }
    public static int majority(int[] arr){
//        HashMap<Integer, Integer> hm = new HashMap<>();
//        for(Integer i : arr){
//            hm.put(i, hm.getOrDefault(i,0) + 1);
//        }
//        for(Integer i : hm.keySet()){
//            if(hm.get(i) > arr.length/2){
//                return i;
//            }
//        }
//        return -1;


        //OPTIMIZED CODE:
        int ele = 0;
        int cnt = 0;

        for(int i=0; i<arr.length; i++){
            if(cnt == 0){
                cnt = 1;
                ele = arr[i];
            }else if(arr[i] == ele){
                cnt++;
            }else{
                cnt--;
            }
        }
        return ele;
    }
}
