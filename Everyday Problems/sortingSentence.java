//https://leetcode.com/problems/sorting-the-sentence/description/
public class sortingSentence {
    public static void main(String[] args) {
      String str = "Hello2 World1";
      System.out.println(sortSentence(str));
    }

    public static String sortSentence(String s) {
        String[] arr = s.split(" ");
        String[] temp = new String[arr.length];
        String res = "";

        for(int i=0; i<arr.length; i++){
            int index = arr[i].charAt(arr[i].length()-1)-'0';
            temp[index-1] = arr[i].substring(0, arr[i].length()-1);
        }

        for(int j=0; j<temp.length; j++){
            res = res + " " + temp[j];
        }

        return res.trim();
    }
}
