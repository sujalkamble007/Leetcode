class Solution {
    int mod = 1_000_000_007;
        int[][] dp;

    public int solve(int[] arr , int i , int prev){
        if(i == arr.length) return 1;

        if(dp[i][prev] != -1) return dp[i][prev];

        int low = Math.max(1 , prev - 1);
        int high = Math.min(arr[i], prev + 1);

        long ans =0;

        for(int val = low ; val <= high ; val++){
            ans = (ans + solve(arr , i+1 , val)) % mod;
        }

        return dp[i][prev] = (int)ans;
    }
        
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        dp = new int[n][101];

        for(int[] row : dp){
            Arrays.fill(row , -1);
        }

        int[] temp = nums;
        long ans = 0;

        for(int i=1 ; i <= temp[0]; i++){
            ans = (ans + solve(temp , 1 ,i)) % mod;
        }

        return (int) ans;
    }
}