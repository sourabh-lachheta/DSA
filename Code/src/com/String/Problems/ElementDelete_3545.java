package com.String.Problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class ElementDelete_3545 {
    public static int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if(map.size() <= k){
            return 0;
        }

        ArrayList<Integer> list = new ArrayList<>(map.values());

        Collections.sort(list);

        int d = 0;
        int rc = map.size() -k;

        for(int i = 0; i<rc; i++){
            d += list.get(i);
        }

        return d;
    }

    public static void main(String[] args){
        String s = "aaabb";
        int k = 2;
        System.out.println(minDeletion(s,k));

    }
}
