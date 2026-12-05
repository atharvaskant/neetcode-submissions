class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);
        
        dfs(candidates, target, 0, new ArrayList<>());

        return result;
    }

    void dfs(int[] candidates, int target, int i, List<Integer> list) {



        if(target == 0) {
            result.add(new ArrayList<>(list));
            return;
        }
                if(i >= candidates.length || target < 0) {
            return;
        }
        
        // chose i 
        list.add(candidates[i]);
        dfs(candidates, target - candidates[i], i+1, list);
        list.remove(list.size() - 1);

        // skip i
        while(i < candidates.length-1 && candidates[i] == candidates[i+1]) {
            i++;
        }
        dfs(candidates, target, i+1, list);

    }
}
