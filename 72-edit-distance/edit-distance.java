
class Solution {

    int[][] dp;

    int fun(int i, int j, String s1, String s2) {

        if (i == s1.length()) {
            return s2.length() - j;
        }

        if (j == s2.length()) {
            return s1.length() - i;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = fun(i + 1, j + 1, s1, s2);
        }

        int insert = 1 + fun(i, j + 1, s1, s2);

        int delete = 1 + fun(i + 1, j, s1, s2);

        int replace = 1 + fun(i + 1, j + 1, s1, s2);

        return dp[i][j] = Math.min(insert, Math.min(delete, replace));
    }

    public int minDistance(String word1, String word2) {

        int n = word1.length();
        int m = word2.length();

        dp = new int[n][m];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return fun(0, 0, word1, word2);
    }
}
