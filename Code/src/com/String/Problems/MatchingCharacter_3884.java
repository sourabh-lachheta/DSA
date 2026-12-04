package com.String.Problems;

public class MatchingCharacter_3884 {
    public static int firstMatchingIndex(String s) {

        int n = s.length();

        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == s.charAt(n-i-1)){
                return i;
            }
        }

        return -1;

    }
    public static void main(String[] args){
        String s = "abcacbc";
        System.out.println(firstMatchingIndex(s));

    }
}
