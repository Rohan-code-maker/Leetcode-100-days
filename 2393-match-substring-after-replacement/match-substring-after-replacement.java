
class Solution {
    public boolean matchReplacement(
        String s,
        String sub,
        char[][] mappings
    ) {

        // Store allowed replacements
        boolean[][] map = new boolean[128][128];

        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                // Direct match or valid replacement
                if (original != target &&
                    !map[original][target]) {

                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
