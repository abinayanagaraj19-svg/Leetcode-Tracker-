// Last updated: 28/12/2026, 16:04:04
1class Solution {
2    public int maxProduct(int[] nums) {
3        Arrays.sort(nums);
4        int i=nums[nums.length-1];
5        int j=nums[nums.length-2];
6        int ot=(i-1)*(j-1);
7        return ot;
8
9    }
10}