class Solution {
    void dfs(int start, int[] nums, List<Integer> cur, List<List<Integer>> res) { 
        
            res.add(new ArrayList<>(cur)); 
         for (int i = start; i < nums.length; i++) { 
            cur.add(nums[i]); 
            dfs(i + 1, nums, cur,res); 
            cur.remove(cur.size() - 1); 
         }
         
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        dfs(0,nums,cur,res);
        return res;
        
    }
}