class Solution {
    public int countHousePlacements(int n) {
        long[] dp = new long[n+1];
        Arrays.fill(dp,-1);
        long ans = helper(n,0,dp);
        return (int)((ans*ans)%1000000007);
    }
    public long helper(int n,int idx,long[] dp) {
        if(idx>=n)return 1;
        if(dp[idx]!=-1)return dp[idx];
        long place = helper(n,idx+2,dp);
        long notPlace = helper(n,idx+1,dp);
        return dp[idx] = (place+notPlace)%1000000007;
    }
}