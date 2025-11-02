public class moveZeroes {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
//        System.out.println(Arrays.toString(MoveZeros(nums)));
        MoveZeroes(nums);
    }
    public static void MoveZeroes(int[] nums) {
        int i = 0 ;
        int j = 0;
        while (j < nums.length){
            if(nums[j] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
            else {
                j++;
            }
        }
        for (int k = 0; k < nums.length; k++) {
            System.out.print(nums[k]);
        }
    }
}

