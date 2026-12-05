package com.String.Problems;

public class StringRemoval_3561 {
    public static String resultingString(String s) {

        StringBuilder str = new StringBuilder();

        for(char ch : s.toCharArray()){

            if(str.length() > 0){


                char last = str.charAt(str.length() -1);

                if(Math.abs(last-ch) == 1 || Math.abs(last - ch) == 25){

                    str.deleteCharAt(str.length()-1);
                    continue;
                }
            }
            str.append(ch);
        }
        return str.toString();
    }
    public static void main(String[] args){
        String s = "abcd";
        System.out.println(resultingString(s));

    }
}
