
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        // s cannot be a subsequence if it is longer
        if (n > m) {
            return false;
        }

        // Matched characters without replacement
        int withoutChange = 0;

        // Matched characters using at most one replacement
        int withChange = 0;

        for (int j = 0; j < m; j++) {

            char ch = t.charAt(j);

            // Match using the replacement state
            if (withChange < n && s.charAt(withChange) == ch) {
                withChange++;
            }

            // Reserve one character for replacement
            withChange = Math.max(withChange, withoutChange + 1);

            // Match without replacement
            if (withoutChange < n && s.charAt(withoutChange) == ch) {
                withoutChange++;
            }

            if (withChange >= n) {
                return true;
            }
        }

        return false;
    }
}
