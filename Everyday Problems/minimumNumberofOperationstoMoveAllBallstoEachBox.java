//GOOGLE QUESTIONS:
//https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/description/

import java.util.Arrays;

public class minimumNumberofOperationstoMoveAllBallstoEachBox {
    public static void main(String[] args) {
        String boxes = "110";
        int[] res = minOperations(boxes);
        System.out.println(Arrays.toString(res));
    }
    public static int[] minOperations(String boxes) {
        int n = boxes.length();
        char ch[] = boxes.toCharArray();
        int left[] = new int[n];
        int count = ch[0]-'0';

        for(int i=1; i<n; i++){
            left[i] = left[i-1] + count;
            count += ch[i]-'0';
        }

        int right[] = new int[n];
        count = ch[n-1]-'0';

        for(int j=n-2; j>=0; j--){
            right[j] = right[j+1] + count;
            count += ch[j]-'0';
        }

        for(int k=0; k<n; k++){
            left[k] += right[k];
        }
        return left;
    }
}
