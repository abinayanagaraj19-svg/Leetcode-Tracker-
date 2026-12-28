# Last updated: 28/12/2026, 14:47:41
1class Solution:
2    def arraySign(self, nums: list[int]) -> int:
3        prod=1
4        for i in  nums:
5            prod*=i
6        if(prod>0):
7            return 1
8        elif(prod==0):
9            return 0
10        else:
11            return -1