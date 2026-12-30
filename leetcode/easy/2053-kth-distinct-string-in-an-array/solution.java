class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++ ){
            // if(map.contains(arr[i])){
            //     map.get(arr[i]).add(1);
            // }
            // else{
            //     map.add(arr[i],1);
            // }
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int pos=0;
        for(int i=0;i<n;i++){
            if(map.get(arr[i])<=1){
                pos++;
            }
            if(pos==k){
                return arr[i];
            }
        }
        return "";
    }
}