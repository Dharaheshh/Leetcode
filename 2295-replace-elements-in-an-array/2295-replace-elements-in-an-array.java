class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.put(nums[i],i);
        for (int[] x : o) {
            int id = map.get(x[0]);
            nums[id] = x[1];
            map.remove(x[0]);
            map.put(x[1],id);
        }
        return nums;
    }
}
