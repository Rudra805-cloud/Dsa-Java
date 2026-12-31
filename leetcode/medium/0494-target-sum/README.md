# Target Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `target`.

You want to build an **expression** out of nums by adding one of the symbols `'+'` and `'-'` before each integer in nums and then concatenate all the integers.

- For example, if `nums = [2, 1]`, you can add a `'+'` before `2` and a `'-'` before `1` and concatenate them to build the expression `"+2-1"`.

Return the number of different **expressions** that you can build, which evaluates to `target`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,1,1], target = 3
Output: 5
Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3

```

 **Example 2:** 

```
Input: nums = [1], target = 1
Output: 1

```

 

 **Constraints:** 

- `1 <= nums.length <= 20`
- `0 <= nums[i] <= 1000`
- `0 <= sum(nums[i]) <= 1000`
- `-1000 <= target <= 1000`

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 64.57%)  
**Memory:** 47 MB (beats 6.71%)  
**Submitted:** 2026-12-31T09:55:10.306Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/target-sum/)