class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum=0, count=0;
        for(int x: nums)
        {
            sum+=x;
            count+= map.getOrDefault(sum-k,0);
            map.merge(sum, 1, Integer::sum);
        }

        return count;
    }
}