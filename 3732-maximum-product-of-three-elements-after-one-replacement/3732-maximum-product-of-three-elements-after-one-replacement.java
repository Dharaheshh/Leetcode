class Solution {
    public long maxProduct(int[] nums) {
        long x = Long.MIN_VALUE;
        long y = Long.MIN_VALUE;
        for (int n : nums) {
            long abs = Math.abs((long) n);
            if (abs > x) {
                y = x;
                x = abs;
            } 
            else if (abs > y) y = abs;
            
        }
        return x * y * 100000;
    }
}