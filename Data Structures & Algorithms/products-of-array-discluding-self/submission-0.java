class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] result = new int[nums.length];

        int zeroCount = 0;
        int product = 1;
        int product0 = 1;

        for(int num:nums) {
            if(num == 0) {
                zeroCount++;
            }
        }

        if(zeroCount > 1) {
            return result;
        }

        for(int num:nums) {
            if(num != 0) {
                product0 = product0 * num;
            }
            product = product * num;
        }

        for(int i=0;i<nums.length;i++) {
            if(nums[i] == 0) {
                result[i] = product0;
            } else {
                result[i] = product/nums[i];
            }
        }

        return result;
        
    }
}  
