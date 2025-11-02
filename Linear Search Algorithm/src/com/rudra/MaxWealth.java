package com.rudra;

import java.util.Arrays;

public class MaxWealth {
    public static void main(String[] args) {
         int [][] arr = {
                 {1,2,3,4},
                 {5,6,7,2},
                 {8,9,1,0}
         };
         int sol = maximumWealth(arr);
        System.out.println(sol);
    }
    public static int maximumWealth(int[][] accounts){
        //person = rol
        //account = col
        int ans = Integer.MIN_VALUE;
        for(int person = 0; person < accounts.length; person++){
            // when you start a new col, take new sum for that row
            int sum = 0;
            for (int account = 0; account < accounts[person].length; account++) {
                sum += accounts[person][account];
            }
            //now we have sum of accounts of persons
            //check with overall ans
            if(sum > ans){
                ans = sum;
            }
        }
        return ans;
    }
}
