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
}