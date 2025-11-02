package com.rudra;

public class StringNdNum {
    public static void main(String[] args) {
        System.out.println(Strr("bAds79dg2h5", 0));
    }
    static String Strr(String inp, int val){
        char[] arr = inp.toCharArray();
        String dis = "Invalid Input";
        int ele;
        String num = "", chr = "";
        for (int i = 0; i < arr.length; i++) {
            ele = arr[i];
            if(ele >= 65 && ele <= 90 || ele >= 95 && ele <= 122){
                chr += arr[i];
            }else {
                num += arr[i];
            }
        }
        if(val == 1){
            return num;
        }else if (val == 0){
            return chr;
        }
        return dis;
    }
}
