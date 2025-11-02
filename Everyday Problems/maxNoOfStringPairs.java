//https://leetcode.com/problems/find-maximum-number-of-string-pairs/description/

public class maxNoOfStringPairs {
    public static void main(String[] args) {
         String[] words = {"cd","ac","dc","ca","zz"};
        System.out.println(maximumNumberOfStringPairs(words));
    }
    public static int maximumNumberOfStringPairs(String[] words) {
        int count = 0;
        for(int i=0; i<words.length; i++){
            for(int j=i+1; j<words.length; j++){
                String str1 = words[i];
                String str2 = words[j];
                char[] arr = str2.toCharArray();
                String temp = "";
                for(int k=arr.length-1; k>=0; k--){
                    temp += arr[k];
                }
                if(str1.equals(temp)){
                    count++;
                }
            }
        }
        return count;
    }
}
