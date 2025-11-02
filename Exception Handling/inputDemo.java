import java.io.BufferedReader;
import java.io.InputStreamReader;

public class inputDemo {
    public static void main(String[] args) throws Exception {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            String str = "";
            str = br.readLine();
        }
        catch(Exception e){
            System.out.println(e);
        }

    }
}
