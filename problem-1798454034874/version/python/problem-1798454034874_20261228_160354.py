# Last updated: 28/12/2026, 16:03:54
1class Solution:
2    def maxProduct(self, nums: list[int]) -> int:
3     f=s=0
4     for i in nums:
5        if i>f:
6            s=f
7            f=i
8        elif i>s:
9            s=i
10     return((f-1)*(s-1))
11        