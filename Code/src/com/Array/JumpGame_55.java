package com.Array;

public class JumpGame_55 {

    public static boolean canJump(int[] nums) {
        return check(nums,0);
    }

    public static boolean check(int[] nums, int index){

        if(index >= nums.length-1){
            return true;
        }

        for(int jump = 1; jump <= nums[index]; jump++){
            if(check(nums, index + jump)){
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args){
        int[] nums = {2,3,1,1,4};
        System.out.println(nums);

    }
}
