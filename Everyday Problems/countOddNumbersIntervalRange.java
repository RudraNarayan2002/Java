//https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/
public class countOddNumbersIntervalRange {
    public static void main(String[] args) {
        System.out.println(countOdds(3,8));
    }
    public static int countOdds(int low, int high) {
        return (high + 1) / 2 - low / 2;
    }

}
//EXPLANATION:
//Intuition :
//        We have to count the number of odd integers in a given range [low, high].
//        Approach :
//        The function countOdds takes two parameters: low and high, which represent the lower and upper bounds of the range, respectively.
//        The calculation performed by the function is as follows:
//        return (high + 1) / 2 - low / 2;
//        The idea behind this calculation is to divide both low and high by 2 and then subtract the result of low / 2 from (high + 1) / 2. This will give us the number of odd integers between low and high, inclusive.
//        For example, if low = 3 and high = 7, the calculation would be:
//        (7 + 1) / 2 - 3 / 2 = 4 - 1 = 3
//        So, the function would return 3, which is the number of odd integers between 3 and 7, inclusive.
//        Explanation to Approach :
//        We are calculating the number of odd integers in the range by using integer division.
//        The expression (high + 1) / 2 calculates the number of odd integers in the range [1, high].
//        The expression low / 2 calculates the number of odd integers in the range [1, low - 1].
//        Finally, the expression (high + 1) / 2 - low / 2 calculates the number of odd integers in the range [low, high].
//        Complexity
//        Time complexity : O(1)
//        Space complexity : O(1)


// Another approach:
//public static int countOdds(int low, int high) {
//    int odd = (high - low)/2;
//
//    if(low %2 == 1 || high %2 == 1)
//        odd++;
//
//    return odd;
//}