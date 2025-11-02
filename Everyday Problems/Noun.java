import java.util.Scanner;
public class Noun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");

        String str = sc.nextLine();
        int n = str.length();
        if(str.charAt(n-1) == 'y'){
            str = str.substring(0, n-1) + "ies";
        }
        else if(str.charAt(n-1) == 's' || str.substring(n-2, n) == "ch" || str.substring(n-2, n) == "sh"){
            str = str.substring(0, n-1) + "es";
        }
        else{
            str = str + "s";
        }
        System.out.println(str);
    }
}
