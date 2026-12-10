class Solution {
    private List<List<String>> res;
    private List<String> path;
    boolean[][] isPanlindrome;

    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        path = new ArrayList<>();
        int len = s.length();
        isPanlindrome = new boolean[len][len];
        for (int i = len - 1; i >= 0; i--) {
            for (int j = i; j < len; j++) {
                if ((j - i <= 2 || isPanlindrome[i + 1][j - 1]) && s.charAt(i) == s.charAt(j)) {
                    isPanlindrome[i][j] = true;
                }
            }
        }
        dfs(s, 0);
        return res;
    }

    private void dfs(String s, int idx) {
        if (idx == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = idx; i < s.length(); i++) {
            if (!isPanlindrome[idx][i]) continue;
            path.add(s.substring(idx, i + 1));
            dfs(s, i + 1);
            path.remove(path.size() - 1);
        }
    }
}
