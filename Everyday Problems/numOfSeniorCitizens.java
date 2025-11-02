//LEETCODE BIWEEKLY CONTEST:
//https://leetcode.com/contest/biweekly-contest-104/problems/number-of-senior-citizens/

public class numOfSeniorCitizens {
    public static void main(String[] args) {
        String[] details = {"7868190130M7522","5303914400F9211","9273338290F4010"};
        System.out.println(countSeniors(details));
    }
    public static int countSeniors(String[] details) {
        String str = "";
        String substr = "";
        int count = 0;
        for(int i=0; i<details.length; i++){
            str = details[i];
            substr = str.substring(11,13);
            int n = Integer.parseInt(substr);
            if(n > 60){
                count++;
            }
        }
        return count;
    }
}
