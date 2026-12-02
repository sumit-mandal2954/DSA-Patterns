class Solution {
    public int CountUnique(int arr[],int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        int r=0;
        int l=0;
        int count=0;
        while(r<arr.length){
            if(map.containsKey(arr[r])){
                map.put(arr[r],map.get(arr[r])+1);
            }else{
                map.put(arr[r],1);
            }
            while(map.size()>k){
                map.put(arr[l],map.get(arr[l])-1);
                if(map.get(arr[l])==0){
                    map.remove(arr[l]);
                }
                l++;
            }
            count += (r-l+1);
            r++;
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return CountUnique(nums,k)-CountUnique(nums,k-1);
    }
}