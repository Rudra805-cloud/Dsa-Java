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