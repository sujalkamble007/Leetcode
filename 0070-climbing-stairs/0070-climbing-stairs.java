class Solution {
    public int solve(int i , int[] dp){
        if(i == 0 ) return 1;
        if(i == 1) return 1;
        //if(i < 0) return 0;

        if(dp[i] != -1) return dp[i];

        int oneStep = solve(i-1 , dp);
        int twoStep = solve(i-2 , dp);

        return dp[i] = oneStep+twoStep;
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];

        Arrays.fill(dp , -1);
        return solve(n , dp);
    }
}