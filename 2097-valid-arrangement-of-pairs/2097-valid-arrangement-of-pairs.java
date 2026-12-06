class Solution {
    public int[][] validArrangement(int[][] pairs) {
           // 1. Create adjacency list
        Map<Integer, List<Integer>> graph = new HashMap<>();

        // 2. Calculate out-degree - in-degree
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);
        }

        // 3. Find starting node
        int startNode = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                startNode = node;
                break;
            }
        }

        // 4. Traverse using Stack
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {

            int curr = stack.peek();

            if (graph.containsKey(curr) && !graph.get(curr).isEmpty()) {

                int next = graph.get(curr).remove(
                    graph.get(curr).size() - 1
                );

                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // 5. Reverse the path
        Collections.reverse(path);

        // 6. Convert path into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    public void main(String[] args) {

        int[][] pairs = {
            {5, 1},
            {4, 5},
            {11, 9},
            {9, 4}
        };

        int[][] result = validArrangement(pairs);

        System.out.println("Valid Arrangement:");

        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair));
        }
    }
}