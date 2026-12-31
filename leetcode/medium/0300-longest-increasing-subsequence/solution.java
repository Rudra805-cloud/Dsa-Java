class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
                     //[ind][preIndex]
                     //memoisation
        // int dp[][]=new int[n][n+1];
       int dp[][]=new int[n+1][n+1];
        for(int i = n-1; i >= 0; i--) {

            for(int j = 0; j <= n; j++) {

                int prev = j-1;

                // Not take
                int nottake = dp[i+1][j];

                // Take
                int take = 0;

                if(prev == -1 || nums[i] > nums[prev]) {
                    take = 1 + dp[i+1][i+1];
                }

                dp[i][j] = Math.max(take, nottake);
            }
            }
        return dp[0][0];
        //memoistaion 
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        // return solve(0,nums,dp,-1);
    }
    public int solve(int i,int nums[],int dp[][],int pre){
        int n=nums.length;
        //base case
        if(i==n){
            return 0;
        }

        if(dp[i][pre+1]!=-1) return dp[i][pre+1];
        //not take

        int nottake=solve(i+1,nums,dp,pre);
        int take=0;

         if(pre == -1 || nums[i] > nums[pre]) {
            take = 1 + solve(i+1, nums, dp,i);
        }
     return   dp[i][pre+1]=Math.max(take,nottake);
    }
}