class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for(int i=0;i<nums.length;i++){
            int l = nums[i],r=nums[i];
            for(int j=i;j<nums.length;j++){
                l = Math.min(l,nums[j]);
                r = Math.max(r,nums[j]);
                ans += r-l;
            }
        }
        return ans;
    }
}