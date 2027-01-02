# 3Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array nums, return all the triplets `[nums[i], nums[j], nums[k]]` such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.

Notice that the solution set must not contain duplicate triplets.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-1,0,1,2,-1,-4]
Output: [[-1,-1,2],[-1,0,1]]
Explanation: 
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
The distinct triplets are [-1,0,1] and [-1,-1,2].
Notice that the order of the output and the order of the triplets does not matter.

```

 **Example 2:** 

```
Input: nums = [0,1,1]
Output: []
Explanation: The only possible triplet does not sum up to 0.

```

 **Example 3:** 

```
Input: nums = [0,0,0]
Output: [[0,0,0]]
Explanation: The only possible triplet sums up to 0.

```

 

 **Constraints:** 

- `3 <= nums.length <= 3000`
- `-105 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 30 ms (beats 89.98%)  
**Memory:** 54.3 MB (beats 98.31%)  
**Submitted:** 2027-01-02T09:50:05.510Z  

```java
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
List<List<Integer>> list = new ArrayList<>();        //sort array
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            //if i>0 and i-1=i move i
            if(i>0 && nums[i-1]==nums[i]) continue;
           int  j=i+1;
            int k=n-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                //becuase array sorted hai and we want sum 0
                //if sum<0 move j and less than k 
                if(sum<0){
                    j++;
                }
                else if(sum>0) k--;
                //means sum 0 hai
                else{
                  ArrayList<Integer>li=new ArrayList<>();
                  li.add(nums[i]);
                  li.add(nums[j]);
                  li.add(nums[k]);
                  list.add(li);
                  j++;
                  k--;
                  while(j<k && nums[j]==nums[j-1]) j++;
                  while(j<k && nums[k]==nums[k+1]) k--;
                }
            }
        }
        return list;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/3sum/)