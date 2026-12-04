class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for(String s : strs)
        {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            groups.computeIfAbsent(new String(c), k-> new ArrayList<>()).add(s);
        }

        List<List<String>> ans = new ArrayList<>(groups.values());

        return ans;
    }
}