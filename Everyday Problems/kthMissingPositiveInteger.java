public class kthMissingPositiveInteger {
    public static void main(String[] args) {
        int[] arr = {2,3,4,7,11};
        int k = 5;
        System.out.println(findKthPositive(arr, k));
    }
    public static int findKthPositive(int[] arr, int k) {
        int i = 0, count = 0, num = 1;
        int temp = 0;

        while(i < arr.length){
            if(num == arr[i]){
                i++;
                num++;
            } else {
                temp = num;
                num++;
                count++;
            }

            if(count == k){
                return temp;
            }
        }

        if(count < k){
            while(count < k){
                temp = num;
                count++;
                num++;
            }
        }
        return temp;
    }
}
