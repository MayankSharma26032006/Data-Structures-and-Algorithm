class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i = 0;i < nums.length;i++){
            sum += nums[i];
        }
        if(sum % 2 != 0) return false;

        int target = sum / 2;
        int[][] dp = new int[nums.length][target + 1];

        for(int[] row : dp){
            Arrays.fill(row,-1);
        }

        return partition(nums,0,0,target,dp);
    }
    public boolean partition(int[] nums,int idx,int total,int target,int[][] dp){
        if(total == target) return true;

        if(idx == nums.length || total > target){
            return false;
        }
        if(dp[idx][total] != -1){
            return dp[idx][total] == 1;
        }
        boolean pick = partition(nums,idx+1,total+nums[idx],target,dp);
        boolean notpick = partition(nums,idx+1,total,target,dp);
        dp[idx][total] = (pick || notpick) ? 1 : 0;
        return pick || notpick;
    }
}