import java.util.HashSet;

public class missingrepeat {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6,6};
        HashSet<Integer> set = new HashSet<>();
        int repeat=0;
        int missing=0;
        for(int i=0; i<arr.length; i++){
            if(set.contains(arr[i])) repeat = arr[i];
            else set.add(arr[i]);
        }
        for (int i = 1; i <= 6; i++) {
            if(!set.contains(i)) missing = i;
        }
        System.out.println("Repeat="+repeat+" Missing="+missing);
    }
}
