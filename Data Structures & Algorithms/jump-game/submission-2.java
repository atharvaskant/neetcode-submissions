class Solution {
    public boolean canJump(int[] nums) {

        int[] dp = new int[nums.length];

        Arrays.fill(dp, -1);

        return dfs(nums, 0, dp);
        
    }

    // denotes where I can reach end from i

    boolean dfs(int[] nums, int i, int[] dp) {

        //base case 

        if(i >= nums.length - 1) {
            dp[i] = 1;
            return true;
        }

        if(dp[i] != -1) {
            return dp[i]==1;
        }

        if(nums[i] == 0) {
            dp[0] = 0;
            return false;
        }

        for(int k=1; k <= nums[i]; k++) {
            if(dfs(nums, i+k, dp)) {
                dp[i+k] = 1;
                return true;
            }
        }

        dp[i] = 0;

        return false;

    }
}
