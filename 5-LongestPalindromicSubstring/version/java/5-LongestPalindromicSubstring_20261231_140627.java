// Last updated: 31/12/2026, 14:06:27
1
2class Solution {
3    public String longestPalindrome(String s) {
4        int n = s.length();
5
6        if (n == 0) {
7            return "";
8        }
9
10        int maxlen = 1;
11        int start = 0;
12
13        boolean[][] dp = new boolean[n][n];
14
15        for (int i = 0; i < n; i++) {
16            dp[i][i] = true;
17        }
18
19        for (int i = 0; i < n - 1; i++) {
20            if (s.charAt(i) == s.charAt(i + 1)) {
21                dp[i][i + 1] = true;
22                maxlen = 2;
23                start = i;
24            }
25        }
26
27        for (int len = 3; len <= n; len++) {
28            for (int i = 0; i <= n - len; i++) {
29
30                int j = i + len - 1;
31
32                if (s.charAt(i) == s.charAt(j) &&
33                    dp[i + 1][j - 1] == true) {
34
35                    dp[i][j] = true;
36
37                    if (len > maxlen) {
38                        maxlen = len;
39                        start = i;
40                    }
41                }
42            }
43        }
44
45        return s.substring(start, start + maxlen);
46    }
47}
48