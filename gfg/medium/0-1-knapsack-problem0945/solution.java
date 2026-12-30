class Solution {
    public int knapsack(int W, int val[], int wt[]) {
         int n=val.length;
         int dp[][]=new int[n][W+1];
         //memoisation
        //  for(int[] row:dp){
        //       Arrays.fill(row,-1);
        //  }
        // solve(0,cap,val,wt,dp);
         //base case tabulation ke liye all base capactity 
         for(int i=wt[0];i<=W;i++){
             dp[0][i]=val[0];
         }
         for(int i=1;i<n;i++){
             for(int cap=0;cap<=W;cap++){
                 int nottake=dp[i-1][cap];
                 int take=Integer.MIN_VALUE;
               //take
                if(wt[i]<=cap){
                take=dp[i-1][cap-wt[i]]+val[i];
               }
               dp[i][cap]=Math.max(take,nottake);
             }
         }
         return dp[n-1][W];
    }
    public int solve(int i,int cap,int val[],int wt[],int dp[][]){
     
        if(i==0) {
            if(wt[i]<=cap) return val[i];
            return 0;
        }
        
        if(dp[i][cap]!=-1) return dp[i][cap];
        
        //not take
        int nottake=solve(i-1,cap,val,wt,dp);
        int take=Integer.MIN_VALUE;
        //take
        if(wt[i]<=cap){
            take=solve(i-1,cap-wt[i],val,wt,dp)+val[i];
        }
        return dp[i][cap] = Math.max(take, nottake);
    }
}
