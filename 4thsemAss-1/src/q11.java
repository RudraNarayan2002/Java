import java.util.ArrayList;

public class q11 {
    public static void main(String[] args) {
          System.out.println(PerRet("", "123"));
        /// System.out.println(permutationCount("", "rabc"));

    }

    static ArrayList<String> PerRet(String p, String up){
        if (up.isEmpty()) {
            ArrayList list = new ArrayList();
            list.add(p);
            return list;
        }

        ArrayList ans = new ArrayList();

        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            ans.addAll(PerRet(f + ch + s, up.substring(1)));
        }
        return ans;
    }
}
