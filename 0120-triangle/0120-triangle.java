class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][]dp = new int[n][n];
        for(int j = 0;j<n;j++){
            dp[n-1][j] = triangle.get(n-1).get(j);
        }
        for(int i = n-2;i>=0;i--){
            for(int j = 0;j<=i;j++){
                int step = dp[i+1][j];
                int step2 = dp[i+1][j+1];
                dp[i][j] = triangle.get(i).get(j)+Math.min(step,step2);
            }
        }
        return dp[0][0];
    }
    // public int min(List<List<Integer>> triangle,int i,int j,int[][]dp){
    //     if(i == triangle.size()-1)return triangle.get(i).get(j);
    //     if(dp[i][j]!=-1)return dp[i][j];
    //     int step = min(triangle,i+1,j,dp);
    //     int step2 = min(triangle,i+1,j+1,dp);
    //     return dp[i][j] = triangle.get(i).get(j)+Math.min(step,step2);
    // }
}