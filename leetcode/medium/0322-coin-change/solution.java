class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int it[]:dp){
            Arrays.fill(it,-1);
        }
        int ans=solve(n-1,coins,amount,dp);
        if(ans==Integer.MAX_VALUE){
         return -1;
        }
        return ans;
    }
    public int solve(int i,int coins[],int amnt,int dp[][]){
        //base case
        if(i==0){
            if(amnt%coins[0]==0){
            return amnt/coins[0];
            }
            return Integer.MAX_VALUE;
        }    
        
        if(dp[i][amnt]!=-1) return dp[i][amnt];
        //nottake
        int nottake=solve(i-1,coins,amnt,dp);
        int take=Integer.MAX_VALUE;
        if(coins[i]<=amnt){
            int res =solve(i,coins,amnt-coins[i],dp);
            if(res!=Integer.MAX_VALUE) take=res+1;
        }
        return dp[i][amnt]=Math.min(take,nottake);
    }
}