import java.util.Scanner;

public class inputLine {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int i=1;
        while(true){
            try{
                System.out.println(i+" "+sc.nextLine());
                i++;
            }catch(Exception e){
                break;
            }
        }
    }
}
