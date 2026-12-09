class Solution {

    public int numDecodings(String s) {

        int n = s.length();
        char[] arr = s.toCharArray();

        int[] dp = new int[n+1];

        dp[0] = 1;

        for(int k=1; k<=n; k++) {
            int i = k-1;
            
            if ((arr[i]-'0') > 0) {
                dp[k] += dp[k-1];
            }

            if (k > 1 && (arr[i-1]-'0') > 0 && ((arr[i-1]-'0')*10 + (arr[i]-'0') < 27)) {
                dp[k] += dp[k-2];
            }
        }


        for (int i=0; i<n+1; i++) {
            System.out.print(dp[i] + ", ");
        }
        return dp[n];
    }
}
