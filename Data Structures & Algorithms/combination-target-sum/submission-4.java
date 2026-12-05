class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);

        dfs(nums, target, new ArrayList<>(), 0);
        return result;
    }

    public void dfs(int[] nums, int target, List<Integer> list, int i) {
        //base case

        if(target == 0) { // found the path
            result.add(new ArrayList<>(list));
            return;
        }

        for(int j=i; j<nums.length; j++) {

            if(target - nums[j] < 0) {
                return;
            }
            list.add(nums[j]);
            dfs(nums, target-nums[j], list, j);
            list.remove(list.size()-1);
        }
    }
}
