class Solution {

    public String longestPalindrome(String s) {

        int n = s.length();

        if (n<2) {
            return s;
        }
        // maintaining states as dp[len][index]
        // dp[l][i] denotes the len of longest palindromic substring in s[i:i+l-1]
        int[][] dp = new int[n+1][n];

        int maxPalIndex = -1;
        int maxPalLen = -1;

        // base case, len 0 and 1 strings are always palindromes
        for (int i=0; i<n; i++) {
            dp[0][i] = 0;
            dp[1][i] = 1;
        }

        for (int l=2; l<n+1; l++) {
            for (int i=0; i<n-l+1; i++) {
                
                // if both chars are ends are same 
                if (
                    (s.charAt(i) == s.charAt(i+l-1)) &&
                    (dp[l-2][i+1] == l-2)
                ) {
                    dp[l][i] = l;
                    maxPalIndex = i;
                    maxPalLen = l;
                } else {

                    if (dp[l-1][i] >= dp[l-1][i+1]) {
                        dp[l][i] = dp[l-1][i];
                        maxPalIndex = (dp[l][i] > maxPalLen) ? (i) : maxPalIndex;
                    } else {
                        dp[l][i] = dp[l-1][i+1];
                        maxPalIndex = (dp[l][i] > maxPalLen) ? (i+1) : maxPalIndex;
                    }
                }

                maxPalLen = Math.max(maxPalLen, dp[l][i]);
            }
        }

        return s.substring(maxPalIndex, maxPalIndex + maxPalLen);
    }
}
