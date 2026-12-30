# Coin Change

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return the **fewest** number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.

 

Original
Java
 **Example 1:** 

```
Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1

```

 **Example 2:** 

```
Input: coins = [2], amount = 3
Output: -1

```

 **Example 3:** 

```
Input: coins = [1], amount = 0
Output: 0

```

 

 **Constraints:** 

- `1 <= coins.length <= 12`
- `1 <= coins[i] <= 231 - 1`
- `0 <= amount <= 104`

## Solution

**Language:** Java  
**Runtime:** 21 ms (beats 35.14%)  
**Memory:** 46.7 MB (beats 27.50%)  
**Submitted:** 2026-12-30T18:13:29.169Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/coin-change/)