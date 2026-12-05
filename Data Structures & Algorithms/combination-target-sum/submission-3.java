class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {

        dfs(nums, target, new ArrayList<>(), 0);
        return result;
    }

    public void dfs(int[] nums, int target, List<Integer> list, int i) {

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
        dfs(nums, target - nums[i], list, i);
        list.remove(list.size() - 1);

        // skip i
        dfs(nums, target, list, i+1);
    }
}
