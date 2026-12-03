class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][]dp = new int[nums.length][nums.length+1];
        for(int[]num:dp){
            Arrays.fill(num,-1);
        }
        return helper(nums,0,-1,dp);
    }
    public int helper(int[]nums,int idx,int prevIdx,int[][]dp){
        if(idx>=nums.length)return 0;
        if(dp[idx][prevIdx+1]!=-1)return dp[idx][prevIdx+1];
        int pick = 0;
        if(prevIdx==-1||nums[idx]>nums[prevIdx]){
            pick = 1+helper(nums,idx+1,idx,dp);
        }
        int skip = helper(nums,idx+1,prevIdx,dp);
        return dp[idx][prevIdx+1] = Math.max(pick,skip);
    }
}