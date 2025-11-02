import java.util.Arrays;

public class displayLongestName {
    public static void main(String[] args) {
        String names[] = { "Geek", "Geeks", "Geeksfor","GeeksforGeek", "GeeksforGeeks" };
        int n = names.length;
        System.out.println(longest(names, n));
    }
    public static String longest(String names[], int n) {
        int max = Integer.MIN_VALUE;
        int[] lenarr = new int[n];
        for(int i=0; i<n; i++){
            lenarr[i] = names[i].length();
        }
        for(int i=0; i<n; i++){
            if(lenarr[i] > max){
                max = lenarr[i];
            }
        }
        int p =  findIndexx(lenarr,max);
        return names[p];
    }

    private static int findIndexx(int[] lenarr, int max) {
        for(int i=0; i< lenarr.length; i++){
            if(lenarr[i] == max) return i;
        }
        return 0;
    }
}
