class Solution {
    public int maxSubArray(int[] nums) {
        
        int maxSum = nums[0];

        int l = 0, r = 0;

        int sum = 0;

        while(r < nums.length) {

            if(sum < 0) {
                sum=0;
            }

            sum = sum + nums[r];
            maxSum = Math.max(sum, maxSum);
            r++;
        }
        return maxSum;

    }
}
