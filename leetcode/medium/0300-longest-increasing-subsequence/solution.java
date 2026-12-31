class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
                     //[ind][preIndex]
        int dp[][]=new int[n][n+1];
        for(int it[]:dp){
            Arrays.fill(it,-1);
        }
        return solve(0,nums,dp,-1);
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