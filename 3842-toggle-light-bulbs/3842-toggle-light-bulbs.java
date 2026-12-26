class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int bulb : bulbs){
            if(map.containsKey(bulb)) map.put(bulb,!map.get(bulb));
            else map.put(bulb,true);
        }
        for(Map.Entry<Integer, Boolean> entry : map.entrySet()){
            if(entry.getValue() == true) ans.add(entry.getKey());
        }
        Collections.sort(ans);
        return ans;
    }
}