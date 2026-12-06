class Solution {

    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        dfs(nums, 0, new ArrayList<>());
        return result;
    }

    void dfs(int[] nums, int i, List<Integer> list) {


        if(i == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }

        //chose i 
        list.add(nums[i]);
        dfs(nums, i+1, list);
        list.remove(list.size() - 1);

        //skip i

        while(i < nums.length-1 && nums[i] == nums[i+1]) {
            i++;
        }
        dfs(nums, i+1, list);
    }
}
