class Solution {

    public int[] countBits(int n) {

        int[] dp = new int[n+1];
        dp[0] = 0;
        int nearestPower = 0;
        for(int i=1;i<=n;i++) {
            if((i & (i-1)) == 0) { //power of 2
                dp[i] = 1;
                nearestPower = i;
                continue;
            }

            dp[i] = dp[nearestPower] + dp[i % nearestPower];
        }

        return dp;
    }
}
