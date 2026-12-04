class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)   return 0;
        Arrays.sort(nums);
        int cur = 1;
        int max = 1;
        // 0 1 1 2 4 5 6 7
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                cur++;
                max = Math.max(cur, max);
            }
            else if (nums[i] == nums[i - 1])    continue;
            else cur = 1;
        }
        return max;
    }
}
