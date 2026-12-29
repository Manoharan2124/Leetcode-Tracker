// Last updated: 12/29/2026, 10:06:31 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int value = 0;
4        int str = 0;
5        for(int i=0;i<nums.length;i++) {
6            if(nums[i] == 1) {
7                value++;
8            }
9            else {
10                value = 0;
11            }
12            str = Math.max(str,value);
13        }
14        return str;
15    }
16}