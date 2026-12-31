// Last updated: 31/12/2026, 09:01:43
1class Solution {
2    public void reverseString(char[] s) {
3        int start=0;
4        int end =s.length-1;
5        while(start<end){
6            char temp=s[start];
7
8            s[start]=s[end];
9            s[end]=temp;
10            start++;
11            end--;
12        }
13
14        
15    }
16}