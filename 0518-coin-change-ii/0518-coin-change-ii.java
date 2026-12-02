class Solution {
    public int change(int amount, int[] coins){
        int[][]dp = new int[coins.length][amount+1];
        for(int[]num:dp){
            Arrays.fill(num,-1);
        }
        return helper(amount,coins,0,dp);
    }
    public int helper(int amount,int[]coins,int idx,int[][]dp){
        if(amount==0)return 1;
        if(idx>=coins.length||amount<0)return 0;
        if(dp[idx][amount]!=-1)return dp[idx][amount];
        int pick = helper(amount-coins[idx],coins,idx,dp);
        int skip = helper(amount,coins,idx+1,dp);
        return dp[idx][amount] = pick+skip;

    }
}