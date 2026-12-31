class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
         int totalSum = 0;
        for(int x : nums){
            totalSum += x;
        }
          if(Math.abs(target) > totalSum) return 0;
        int dp[][]=new int[n][2 * totalSum + 1];
        for(int it[]:dp){
            Arrays.fill(it,-1);
        }
        return solve(n-1,nums,target,dp,totalSum);
    }
    public int solve(int i,int nums[],int sum,int dp[][],int totalsum){
        //base case
        if(sum > totalsum || sum < -totalsum) return 0;
        if(i==0){
    int count = 0;

    if(sum + nums[0] == 0) count++;
    if(sum - nums[0] == 0) count++;

    return count;
}
        //in java dp index can not negative for that we do 
//       int index = -2 + 6; // 4
//       dp[i][index]; Valid  actual sum me se minus
// Actual sum:  -6 -5 -4 -3 -2 -1  0  1  2  3  4  5  6
// DP index:     0  1  2  3  4  5  6  7  8  9 10 11 12

        int ind=sum+totalsum;
        if(dp[i][ind]!=-1) return dp[i][ind];
        //opposite isliye kyoki sum==0 means ans sahi 
    //sum means add +
      int add=solve(i-1,nums,sum+nums[i],dp,totalsum);
    //sub means add -
    int sub=solve(i-1,nums,sum-nums[i],dp,totalsum);
       return dp[i][ind]=add+sub;
    }
}