class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][]dp = new int[coins.length][amount+1];
        for(int[] num:dp){
            Arrays.fill(num,-1);
        }
        int ans = helper(coins,0,amount,dp);
        return ans==Integer.MAX_VALUE ? -1 : ans;
    }
    public int helper(int[]coins,int idx,int amount,int[][]dp){
        if(amount==0)return 0;
        if(idx>=coins.length||amount<0)return Integer.MAX_VALUE;
        if(dp[idx][amount]!=-1)return dp[idx][amount];
        int pick = helper(coins,idx,amount-coins[idx],dp);
        if(pick!=Integer.MAX_VALUE){
            pick++;
        }
        int skip = helper(coins,idx+1,amount,dp);
        return dp[idx][amount] = Math.min(pick,skip);
    }
}