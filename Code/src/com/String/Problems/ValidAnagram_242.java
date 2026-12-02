package com.String.Problems;

import java.util.Arrays;

public class ValidAnagram_242 {

    public static String sort(String str){
        char[] c = str.toCharArray();
        Arrays.sort(c);
        return String.valueOf(c);
    }
    public static boolean isAnagram(String s, String t) {
        /*if(s.length() != t.length()){
            return false;
        }
        int x  = 0;
        while( x < s.length()){
            int count = 0;
            for(int i = 0; i<s.length(); i++){
                if(s.charAt(x) == s.charAt(i)){
                    count++;
                }
            }
            for(int i= 0; i<t.length(); i++){
                if(s.charAt(x) == t.charAt(i)){
                    count--;
                }
            }
            if(count != 0){
                return false;
            }
            x++;
        }
        return true;*/


       s = sort(s);
       t = sort(t);

       if(s.length() == t.length()){
           for(int i = 0; i<s.length(); i++) {
               if (s.charAt(i) != t.charAt(i)) {
                   return false;
               }
           }
       }else{
           return false;
       }


        return true;




    }

    public static void main(String[] args){
        String s = "cat";
        String t = "rat";
        System.out.println(isAnagram(s,t));
    }
}
