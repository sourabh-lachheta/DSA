package com.maths.problem;

public class UglyNumberIII_1201 {

    public static int nthUglyNumber(int n, int a, int b, int c) {

        int num = 1;
        int count = 0;
        int ans = 0;

        while(count != n) {

            if(num % a == 0 || num % b == 0 || num % c == 0) {
                count++;
                ans = num;
            }

            num++;
        }

        return ans;
    }

    public static void main(String[] args){
        System.out.println(nthUglyNumber(3,2,3,5));
    }

}
