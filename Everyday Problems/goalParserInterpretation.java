//https://leetcode.com/problems/goal-parser-interpretation/description/

public class goalParserInterpretation {
    public static void main(String[] args) {
       String command = "G()(al)";
        System.out.println(interpret(command));
    }
    public static String interpret(String command) {
        String str = "";
        for(int i=0; i<command.length(); i++){
            if(command.charAt(i) == 'G'){
                str += 'G';
            }else if(command.charAt(i) == '('){
                if(command.charAt(i+1) == ')'){
                    str += 'o';
                    i += 1;
                }else if(command.substring(i+1, i+3).equals("al") && command.charAt(i+3) == ')'){
                    str += "al";
                }
            }
        }
        return str;
    }
}
