# Longest Increasing Subsequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, return *the length of the longest **strictly increasing** subsequence***.

 

Original
Java
 **Example 1:** 

```
Input: nums = [10,9,2,5,3,7,101,18]
Output: 4
Explanation: The longest increasing subsequence is [2,3,7,101], therefore the length is 4.

```

 **Example 2:** 

```
Input: nums = [0,1,0,3,2,3]
Output: 4

```

 **Example 3:** 

```
Input: nums = [7,7,7,7,7,7,7]
Output: 1

```

 

 **Constraints:** 

- `1 <= nums.length <= 2500`
- `-104 <= nums[i] <= 104`

 

 **Follow up:**  Can you come up with an algorithm that runs in `O(n log(n))` time complexity?

## Solution

**Language:** Java  
**Runtime:** 386 ms (beats 12.38%)  
**Memory:** 237.3 MB (beats 5.64%)  
**Submitted:** 2026-12-31T14:25:37.317Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/longest-increasing-subsequence/)