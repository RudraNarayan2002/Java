//https://practice.geeksforgeeks.org/contest/job-a-thon-20-hiring-challenge/problems/#


public class lovelyCards {
    public static void main(String[] args) {
      int[] cards = {2, 1, 4};
      int n = cards.length;
        System.out.println(LovelyCards(n, cards));
    }
    public static boolean LovelyCards(int N, int cards[]){
        // Code Here
        int odd = 0, even = 0;
        for(int card : cards){
            if(card % 2 == 0){
                odd = 1;
            }else{
                even = 1;
            }
        }

        if(odd*even == 1) return true;
        else return false;
    }
}
