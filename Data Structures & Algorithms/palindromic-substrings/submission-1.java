class Solution {
    public int countSubstrings(String s) {
        
        int n = s.length();

        if (n<2) {
            return n;
        }

        boolean[][] dp = new boolean[n+1][n];

        for (int i=0; i<n; i++) {
            dp[0][i] = dp[1][i] = true;
        }

        int count = n;

        for (int l = 2; l<n+1; l++) {
            for (int i=0; i<n-l+1; i++) {
                if (s.charAt(i) == s.charAt(i+l-1) && dp[l-2][i+1]) {
                    dp[l][i] = true;
                    count++;
                }
            }
        }

        return count;
    }
}
