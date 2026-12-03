class Solution {
    public int CountNice(int nums[], int k) {
        int r = 0;
        int l = 0;
        int count = 0;
        int ans = 0;
        while (r < nums.length) {
            if (nums[r] % 2 != 0)
                count++;
            while (count > k) {
                if (nums[l] % 2 != 0) {
                    count--;
                }
                l++;
            }
            ans += r-l+1;
            r++;
        }
        return ans;
    }

    public int numberOfSubarrays(int[] nums, int k) {
        return CountNice(nums, k) - CountNice(nums, k - 1);
    }
}