# 0 - 1 Knapsack Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two arrays,  **val[]** and **wt[]**, where each element represents the value and weight of an item respectively, and an integer  **W** representing the maximum capacity of the knapsack (the total weight it can hold).

- Put the items into the knapsack such that the total value obtained is maximum without exceeding the capacity W.
- You can either include an item completely or exclude it entirely, fractional selection of items is not allowed.
- Each item is available only once.

 **Examples :** 

```
Input: W = 4, val[] = [1, 2, 3], wt[] = [4, 5, 1]
Output: 3
Explanation: Choose the last item, which weighs 1 unit and has a value of 3.
``` ```
Input: W = 3, val[] = [1, 2, 3], wt[] = [4, 5, 6] 
Output: 0
Explanation: Every item has a weight exceeding the knapsack's capacity (3).
``` ```
Input: W = 5, val[] = [10, 40, 30, 50], wt[] = [5, 4, 2, 3] 
Output: 80
Explanation: Choose the third item (value 30, weight 2) and the last item (value 50, weight 3) for a total value of 80.
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:54:31.615Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1)