# Last updated: 31/12/2026, 09:05:47
1class Solution:
2    def reverseString(self, s: list[str]) -> None:
3        start=0
4        end=len(s)-1
5        while start<end:
6            temp=s[start]
7            s[start]=s[end]
8            s[end]=temp
9            start+=1
10            end-=1
11
12        