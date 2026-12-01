class Solution {

    public int MinJump(int arr[], int idx, int dp[]) {

        if (idx >= arr.length - 1)
            return 0;

        if (arr[idx] == 0)
            return Integer.MAX_VALUE;
            
        if (dp[idx] != -1)
            return dp[idx];

        int min = Integer.MAX_VALUE;

        for (int i = 1; i <= arr[idx]; i++) {

            int next = MinJump(arr, idx + i, dp);

            if (next != Integer.MAX_VALUE) {
                int take = 1 + next;
                min = Math.min(min, take);
            }
        }

        return dp[idx] = min;
    }

    public int jump(int[] nums) {

        int dp[] = new int[nums.length];
        Arrays.fill(dp, -1);

        return MinJump(nums, 0, dp);
    }
}