# Last updated: 28/12/2026, 15:12:55
1class Solution:
2    def rotate(self, nums: list[int], k: int) -> None:
3        n=len(nums)
4        k%=n
5        nums.reverse()
6        nums[:k]=reversed(nums[:k])
7        nums[k:]=reversed(nums[k:])
8        
9        