class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum % k == 0)
                count++;

            int rem = sum % k;
            if(rem<0){
                rem +=k;
            }

            if (map.containsKey(rem)) {
                count += map.get(rem);
            }
            if (map.containsKey(rem)) {
                map.put(rem, map.get(rem) + 1);
            } else {
                map.put(rem, 1);
            }
        }
        return count;
    }
}