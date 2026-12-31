class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int it[]:dp){
           Arrays.fill(it,-1);
        }
        int ans=solve(n-1,coins,amount,dp);
        return ans;
    }
    public int solve(int i,int coins[],int amnt,int dp[][]){
        
        if(amnt==0){
            return 1;
        }
        //base case
        if(i==0){
            if(amnt%coins[0]==0){
            return 1;
            }
            return 0;
        }    
        
        if(dp[i][amnt]!=-1) return dp[i][amnt];
        //nottake
        int nottake=solve(i-1,coins,amnt,dp);
        int take=0;
        if(coins[i]<=amnt){
             take=solve(i,coins,amnt-coins[i],dp);
          
        }
        return dp[i][amnt]=take+nottake;
    }
}