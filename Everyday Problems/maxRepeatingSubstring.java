public class maxRepeatingSubstring {
    public static void main(String[] args) {
        System.out.println(maxRepeating("ababc", "ab"));
    }
    public static int maxRepeating(String sequence, String word) {
        if(word.length() > sequence.length()){
            return 0;
        }
        int ans = 0;
        StringBuilder sb = new StringBuilder("");
        while(sb.length() <= sequence.length()){
            sb.append(word);
            if(sequence.contains(sb)) ans++;
            else break;
        }
        return ans;
    }
}
