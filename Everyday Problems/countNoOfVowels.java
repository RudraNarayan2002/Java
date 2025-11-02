//CONTEST QUESTION.
//6315. Count the Number of Vowel Strings in Range
//        User Accepted:9281
//        User Tried:9618
//        Total Accepted:9466
//        Total Submissions:11324
//        Difficulty:Easy
//        You are given a 0-indexed array of string words and two integers left and right.
//        A string is called a vowel string if it starts with a vowel character and ends with a vowel character where vowel characters are 'a', 'e', 'i', 'o', and 'u'.
//        Return the number of vowel strings words[i] where i belongs to the inclusive range [left, right].


public class countNoOfVowels {
    public static void main(String[] args) {
         String[] words = {"are","amy","u"};
         int left =0, right = 2;
        System.out.println(vowelStrings(words,left, right));
    }

     public static int vowelStrings(String[] words, int left, int right) {
        int count = 0;
        for(int i=left; i<=right; i++){
            int len = words[i].length();
            if(isVowel(words[i].charAt(0)) && isVowel(words[i].charAt(len-1))){
                count++;
            }
        }

        return count;
    }
    public static boolean isVowel(char letter) {
        String vowels = "aeouiAEOUI";
        return vowels.indexOf(letter) != -1;
    }
}
