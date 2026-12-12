class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, right = 0, res = 0, maxFreq = 0;
        int[] freq = new int[26];
        while (right < s.length()) {
            int idx = s.charAt(right) - 'A';
            freq[idx]++;
            maxFreq = Math.max(maxFreq, freq[idx]);

            while (right - left + 1 > maxFreq + k) {
                freq[s.charAt(left++) - 'A']--;
            }
            res = Math.max(res, right - left + 1); 
            right++;
        }
        return res;
    }
}
