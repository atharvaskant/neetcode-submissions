class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        dfs(nums, target, result, new ArrayList<>(), 0);
        return result;
    }

    public void dfs(int[] nums, int target, List<List<Integer>> result, List<Integer> list, int i) {

        if(i >= nums.length || target < 0) {
            return;
        }
        //base case

        if(target == 0) { // found the path
            result.add(new ArrayList<>(list));
            return;
        }

        // chose i 
        list.add(nums[i]);
        dfs(nums, target - nums[i], result, list, i);
        list.remove(list.size() - 1);

        // skip i
        dfs(nums, target, result, list, i+1);
    }
}
