class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int curSum = 0;
        for (int num: nums) {
            curSum += num;
        }

        int sum = n * (n + 1) / 2;
        return sum - curSum;
    }
}
