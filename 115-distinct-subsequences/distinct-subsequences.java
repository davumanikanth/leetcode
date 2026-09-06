class Solution {
    public int solve(int i,int j,String s,String t,int[][] dp)
    {

        if(j<0) return 1;
        if(i<0 && j>=0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int nottake=solve(i-1,j,s,t,dp);
        int take=0;
        if(s.charAt(i)==t.charAt(j))
        {
            take=solve(i-1,j-1,s,t,dp);
        }
        return dp[i][j]=take+nottake;
    }
    public int numDistinct(String s, String t) {
        int[][] dp=new int[s.length()+1][t.length()+1];
        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
         return solve(s.length()-1,t.length()-1,s,t,dp);
        
    }
}