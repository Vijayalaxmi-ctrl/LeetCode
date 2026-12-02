
import java.util.*;

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        // Step 1: Create graph
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        char[] result = s.toCharArray();

        // Step 2: Find connected components
        for (int i = 0; i < n; i++) {

            if (visited[i]) continue;

            List<Integer> indices = new ArrayList<>();
            Stack<Integer> stack = new Stack<>();

            stack.push(i);
            visited[i] = true;

            while (!stack.isEmpty()) {

                int node = stack.pop();
                indices.add(node);

                for (int neighbor : graph.get(node)) {

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        stack.push(neighbor);
                    }
                }
            }

            // Step 3: Collect and sort characters
            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(indices);
            Collections.sort(chars);

            // Step 4: Put sorted characters at sorted indices
            for (int j = 0; j < indices.size(); j++) {
                result[indices.get(j)] = chars.get(j);
            }
        }

        return new String(result);
    }
}
