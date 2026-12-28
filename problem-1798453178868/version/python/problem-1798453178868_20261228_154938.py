# Last updated: 28/12/2026, 15:49:38
1class Solution:
2    def maxProduct(self, nums: list[int]) -> int:
3        nums.sort()
4        i=nums[-1]
5        j=nums[-2]
6        ot=(i-1)*(j-1)
7        return ot