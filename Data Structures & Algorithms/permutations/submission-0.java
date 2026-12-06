class Solution {

    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {

        dfs(nums, 0, new ArrayList<>(), new boolean[nums.length]);

        return result;
        
    }


    void dfs(int[] nums, int i, List<Integer> list, boolean[] visited) {

        if(i == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }


        for(int k=0; k<nums.length;k++) {

            if(!visited[k]) {
                list.add(nums[k]);
                visited[k] = true;
                dfs(nums, i+1, list, visited);
                list.remove(list.size() - 1);
                visited[k] = false;
            }

        }

    }



}
