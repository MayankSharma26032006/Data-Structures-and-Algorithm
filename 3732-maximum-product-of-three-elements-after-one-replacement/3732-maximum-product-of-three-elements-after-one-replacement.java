class Solution {
    public long maxProduct(int[] nums) {
        long max = 0, smax = 0;
        for(int x : nums) {
            long val = Math.abs((long)x);
            if(val > max) {
                smax = max;
                max = val;
            }
            else if(val > smax) {
                smax = val;
            }
        }

        return max * smax * 100000;
    }
}