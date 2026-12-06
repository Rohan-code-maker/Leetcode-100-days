
import java.util.*;

class Solution {

    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Perform DFS
        dfs(start);

        // Reverse the result
        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node) {

        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {

            int next = stack.pop();

            dfs(next);

            result.add(new int[]{node, next});
        }
    }
}
