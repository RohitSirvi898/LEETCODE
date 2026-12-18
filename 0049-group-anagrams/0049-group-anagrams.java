class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        for(String str : strs){
            String sorted = sortString(str);
            if(!map.containsKey(sorted)){
                map.put(sorted,new ArrayList<>());
            }
            map.get(sorted).add(str);
        }

        List<List<String>> ans = new ArrayList<>();
        for(List<String> list : map.values()){
            ans.add(list);
        }
        return ans;
    }
    public String sortString(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray())
            count[c - 'a']++;

        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < 26; i++)
            for (int j = 0; j < count[i]; j++)
                sb.append((char)('a' + i));
        return sb.toString();
    }
}