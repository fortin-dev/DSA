/*
    283. Move Zeroes
    Easy
    Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.

    Note that you must do this in-place without making a copy of the array.
*/
// Using Two Pointer : O(n)tc
class Solution {
    public void moveZeroes(int[] nums) {
        int l =0, r =1;
        while(r<nums.length && l<nums.length){
            if(nums[l] == 0){
                if(nums[r]!=0){
                    nums[l] = nums[r];
                    nums[r] =0;
                    l+=1;
                    r+=1;
                }else{
                    r++;
                }
            }else{
                l++;
                r=l+1;
            }
        }
    }
}