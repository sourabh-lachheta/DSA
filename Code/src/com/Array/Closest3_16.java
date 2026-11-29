package com.Array;

public class Closest3_16 {
    public static int threeSumClosest(int[] nums, int target) {
        int sum = nums[0] + nums[1] + nums[2];
        int diff = Math.abs(target - sum);
        int closestSum = sum;
        for(int i = 0; i<nums.length; i++){
            for(int j = i+1; j<nums.length; j++){
                for(int k = j+1; k<nums.length; k++){
                    sum = nums[i] + nums[j] + nums[k];
                    int current = Math.abs(target - sum);
                    if(diff > current){
                        diff = current;
                        closestSum = sum;
                    }
                    if(current == 0){
                        return sum;
                    }
                }
            }
        }
        return closestSum;
    }

    public static void main(String[] args){
        int[] nums = {0,0,0};
        int target = 1;
        System.out.println(threeSumClosest(nums, target));
    }
}
