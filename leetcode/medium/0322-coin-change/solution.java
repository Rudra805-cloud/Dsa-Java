class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        
         for(int i=0;i<=amount;i++){
            if(i%coins[0]==0){
            dp[0][i]=i/coins[0];
            }
             else{
        dp[0][i] = Integer.MAX_VALUE;
    }
         }
         for(int i=1;i<n;i++){
            for(int j=0;j<=amount;j++){
                int nottake=dp[i-1][j];
                int take=Integer.MAX_VALUE;
        if(coins[i]<=j){
            int res =dp[i][j-coins[i]];
            if(res!=Integer.MAX_VALUE) take=res+1;
        }
         dp[i][j]=Math.min(take,nottake);
            }
         }
          if(dp[n-1][amount]==Integer.MAX_VALUE){
         return -1;
        }
        return dp[n-1][amount];
        //memoisation
        // for(int it[]:dp){
        //     Arrays.fill(it,-1);
        // }
        //int ans=solve(n-1,coins,amount,dp);
        // if(ans==Integer.MAX_VALUE){
        //  return -1;
        // }
        // return ans;
    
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