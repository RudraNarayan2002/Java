import java.util.Locale;

public class Sonam {
    public static int memServer1(int[] req) {
        int answer = 0;
        int n = req.length;
        for(int i = 0; i < n; i+=2) {
            answer += req[i];
        }
        return answer;
    }
}
