class Solution {
    public int minDistance(String word1, String word2){
        int[][]dp = new int[word1.length()][word2.length()];
        for(int[]num:dp){
            Arrays.fill(num,-1);
        }
        return helper(word1,word2,0,0,dp);
    }
    public int helper(String word1, String word2,int i, int j,int[][]dp){
        if(i>=word1.length())return word2.length()-j;
        if(j>=word2.length())return word1.length()-i;
        if(word1.charAt(i)==word2.charAt(j))return helper(word1,word2,i+1,j+1,dp);
        if(dp[i][j]!=-1)return dp[i][j];
        int a = 1+helper(word1,word2,i+1,j,dp);
        int b = 1+helper(word1,word2,i,j+1,dp);
        return dp[i][j] = Math.min(a,b);
    }
}