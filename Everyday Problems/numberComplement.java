import java.util.Arrays;

public class numberComplement {
    public static void main(String[] args) {
        int num = 5;
        int[] bin = new int[50];
        int idx  = 0;
        while(num > 0){
            bin[idx++] = num % 2;
            num /= 2;
        }
        for(int i = idx-1;i >= 0;i--){
            System.out.print(bin[i]);
        }
        System.out.println();
        for(int i = idx-1;i >= 0;i--){
            if(bin[i] == 1){
                bin[i] = 0;
            }else if(bin[i] == 0){
                bin[i] = 1;
            }
        }
        String res = "";
        for(int i = idx-1;i >= 0;i--){
            res += bin[i];
        }
        System.out.println(res);
        int res1 = Integer.parseInt(res);
        System.out.println(res1);
    }
}
