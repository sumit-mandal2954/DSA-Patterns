class Solution {
    public boolean canJump(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            int jump = i;
            jump += nums[i];
             if(i>max)return false;
            max = Math.max(jump, max);
        }
        return true;
    }
}