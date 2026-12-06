class Solution {

    List<List<Integer>> result = new ArrayList<>();


    public List<List<Integer>> subsets(int[] nums) {


        helper(nums, 0, new ArrayList<>());

        return result;
        
    }

    void helper(int[] nums, int i, List<Integer> list) {

        if(i == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }

        // chose i

        list.add(nums[i]);

        helper(nums, i+1, list);

        list.remove(list.size() - 1);

        helper(nums, i+1, list);

    }
}
