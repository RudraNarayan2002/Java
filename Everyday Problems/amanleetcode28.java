public class amanleetcode28 {
    public static int strStr(String haystack, String needle) {
        int n = needle.length();
        String s = "";
        for(int i = 0; i <= haystack.length()-n; i++) {
            s = haystack.substring(i, i+n);
            if(s == needle)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        String haystack = "sadbutsad";
        String needle = "sad";
        System.out.println(strStr(haystack, needle));
    }
}
