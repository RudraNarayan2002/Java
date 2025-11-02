public class findMostRepeatedWord {
    public static void main(String[] args) {
       String str = "good bad bad good good";
        System.out.println(findRepeatedWord(str));
    }
    public static String findRepeatedWord(String s){
        String maxOccurenceWord = "";
        if(s == null || s.isEmpty()){
            return "Given input is empty or null";
        }else {
            String[] words = s.split(" ");
            int temp = 0;
            for (int i = 0; i < words.length; i++) {
                int counter = 0;
                for (int j = 1; j < words.length; j++) {
                    if(words[i].equals(words[j])){
                        counter++;
                    }
                }
                temp = Math.max(temp,counter);
                if(counter >= temp){
                    maxOccurenceWord = words[i];
                }
            }
        }
        return maxOccurenceWord;
    }
}
