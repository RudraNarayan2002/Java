//https://practice.geeksforgeeks.org/problems/extract-the-integers4428/1?page=1&category[]=Strings&sortBy=difficulty

import java.util.ArrayList;
import java.util.Arrays;

public class extractIntegers {
    public static void main(String[] args) {
        String s = "1: Prakhar Agrawal, 2: Manish Kumar Rai, 3: Rishabh Gupta56";
        ArrayList<String> res;
        res = extractIntegerWords(s);
        System.out.println(res);
    }
    public static ArrayList<String> extractIntegerWords(String str)
    {
        // code here
        ArrayList<String> a=new ArrayList<String>();
        for(int i=0;i<str.length();i++)
        {
            String s="";
            char ch=str.charAt(i);
            if(ch>='0' && ch<='9')
            {
                s+=ch;
                for(int j=i+1;j<str.length();j++)
                {
                    if(str.charAt(j)>='0' && str.charAt(j)<='9') {
                        s+=str.charAt(j);
                        ++i;
                    }
                    else
                        break;
                }
                a.add(s);
            }
        }
        return a;
    }
}
