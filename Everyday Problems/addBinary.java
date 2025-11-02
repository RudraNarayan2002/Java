public class addBinary {
    public static void main(String[] args) {
        System.out.println(addBinary("1001", "1000"));
    }
    public static String addBinary(String a, String b) {
        int i = a.length()-1;
        int j = b.length()-1;
        int d1;
        int d2;
        int sum;
        int digit;
        int carry = 0;
        String ans = "";
        while(i >= 0 || j >= 0 || carry == 1){
            d1 = 0;
            d2 = 0;
            if(i >= 0){
                d1 = a.charAt(i) - '0';
            }
            if(j >= 0){
                d2 = b.charAt(j) - '0';
            }
            sum = d1 + d2 + carry;
            digit = sum % 2;
            carry = sum / 2;
            ans = digit + ans;
            i--;
            j--;
        }
        return ans;
    }
}
