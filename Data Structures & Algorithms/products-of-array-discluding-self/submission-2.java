class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] result = new int[n];
        result[0] = 1;
        int pref = 1;
        int suff = 1;
        for(int i=1;i<n;i++) {
            pref = pref * nums[i-1];
            result[i] = pref;
        }

        for(int i=n-2;i>=0;i--) {
            suff = suff * nums[i+1];
            pref = result[i];
            result[i] = pref * suff;
        }

        return result;
    }
}  
