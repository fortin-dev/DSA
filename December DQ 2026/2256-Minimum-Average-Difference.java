/*
    2256. Minimum Average Difference
    Medium
    You are given a 0-indexed integer array nums of length n.

    The average difference of the index i is the absolute difference between the average of the first i + 1 elements of nums and the average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.

    Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.

    Note:
    The absolute difference of two numbers is the absolute value of their difference.
    The average of n elements is the sum of the n elements divided (integer division) by n.
    The average of 0 elements is considered to be 0.
*/

// Simple Solution, calculated total before hand and reducing from right and adding it to right as we move throught the array : O(n+n)tc
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0, left = 0, best = Long.MAX_VALUE;
        for (int x : nums)
            total += x;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long diff = Math.abs(left / (i + 1) - (total - left) / Math.max(n - i - 1, 1)); 
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}