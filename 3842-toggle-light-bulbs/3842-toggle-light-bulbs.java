class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : bulbs) map.put(n, map.getOrDefault(n,0)+1);
        List<Integer> ans = new ArrayList<>();
        for (int n : map.keySet()) {
            if (map.get(n) % 2 != 0) ans.add(n);
        }
        Collections.sort(ans);
        return ans;
    }
}