class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
      int lsum[] = new int[n];
      lsum[0] = nums[0];
      int rsum[] = new int[n];
        rsum[n-1] = nums[n-1];

      for(int i=1;i<n;i++){
        lsum[i] = nums[i]+lsum[i-1];
      }
       for(int i=n-2;i>=0;i--){
        rsum[i] = nums[i]+rsum[i+1];
      }
      int i=0;
      int j=0;
      while(i<n&&j<n){
        if(lsum[i]==rsum[j])return i;
        i++;
        j++;
      }
      return -1;
    }
}