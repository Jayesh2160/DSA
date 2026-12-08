class Solution {
    public void dfs(int start, int[] nums, List<Integer> cur, List<List<Integer>> res){
        Arrays.sort(nums);
        res.add(new ArrayList<>(cur));
        for(int i= start; i<nums.length;i++)
        {
            if (i > start && nums[i] == nums[i - 1]) continue;
            else {
                cur.add(nums[i]);
                dfs(i+1,nums, cur, res);
                cur.remove(cur.size()-1);
            }
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();

        dfs(0,nums,cur,res);

        return res;
    }
}