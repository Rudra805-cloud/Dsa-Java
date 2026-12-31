# Coin Change II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return *the number of combinations that make up that amount*. If that amount of money cannot be made up by any combination of the coins, return `0`.

You may assume that you have an infinite number of each kind of coin.

The **final** answer is **guaranteed** to fit into a signed **32-bit** integer.

 

Original
Java
 **Example 1:** 

```
Input: amount = 5, coins = [1,2,5]
Output: 4
Explanation: there are four ways to make up the amount:
5=5
5=2+2+1
5=2+1+1+1
5=1+1+1+1+1

```

 **Example 2:** 

```
Input: amount = 3, coins = [2]
Output: 0
Explanation: the amount of 3 cannot be made up just with coins of 2.

```

 **Example 3:** 

```
Input: amount = 10, coins = [10]
Output: 1

```

 

 **Constraints:** 

- `1 <= coins.length <= 300`
- `1 <= coins[i] <= 5000`
- All the values of `coins` are **unique**.
- `0 <= amount <= 5000`

## Solution

**Language:** Java  
**Runtime:** 23 ms (beats 22.33%)  
**Memory:** 56.9 MB (beats 20.66%)  
**Submitted:** 2026-12-31T13:17:26.645Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/coin-change-ii/)