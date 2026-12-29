class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int ele : bulbs) map.put(ele, map.getOrDefault(ele, 0) + 1);

        List<Integer> ans = new ArrayList<>();
        for(int key : map.keySet()){
            int freq = map.get(key);
            if(freq % 2 != 0) ans.add(key);
        }

        Collections.sort(ans);
        return ans;
    }
}