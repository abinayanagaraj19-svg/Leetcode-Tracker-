// Last updated: 28/12/2026, 14:29:59
1class Solution {
2    public void rotate(int[] nums, int k) {
3         int n=nums.length;
4         k%=n;
5         reverse(nums,0,n-1);
6         reverse(nums,0,k-1);
7         reverse(nums,k,n-1);
8    }
9    public void reverse(int[]arr,int start,int end){
10        while(start<end){
11            int t=arr[start];
12            arr[start]=arr[end];
13            arr[end]=t;
14            start++;
15            end--;
16        }
17    }
18    
19}