import java.util.Arrays;

public class separate012inArray {
    public static void main(String[] args) {
        int[] arr = {1,2,0,0,1,2,0,1};
        separate012(arr);
    }
//    public static void separate012(int[] arr){
//        int count0 = 0, count1 = 0;
//        int count2 = 0;
//        for(int i=0; i<arr.length; i++){
//            if(arr[i] == 0){
//                count0++;
//            } else if (arr[i] == 1) {
//                count1++;
//            }
//        }
//        for(int i=0; i<count0; i++){
//            arr[i] = 0;
//        }
//        count1 = arr.length - count0;
//        for(int i=count0; i<count1; i++){
//            arr[i] = 1;
//        }
//        count2 = arr.length - (count1+count0);
//        for(int i=count1; i<count2; i++){
//            arr[i] = 2;
//        }
//        System.out.println(Arrays.toString(arr));
//    }
    public static void separate012(int a[])
    {
        // code here
        int lo = 0, mid = 0;
        int hi = a.length-1;
        int temp;

        while(mid <= hi){
            switch(a[mid]){
                case 0:{
                    temp = a[lo];
                    a[lo] = a[mid];
                    a[mid] = temp;
                    lo++;
                    mid++;
                    break;
                }
                case 1:{
                    mid++;
                    break;
                }
                case 2:{
                    temp = a[mid];
                    a[mid] = a[hi];
                    a[hi] = temp;
                    hi--;
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
