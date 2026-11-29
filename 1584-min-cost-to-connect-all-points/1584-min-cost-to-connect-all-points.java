class Solution {
    public int minCostConnectPoints(int[][] points) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int dist = Math.abs(
                        Math.abs(points[i][0] - points[j][0])
                                + Math.abs(points[i][1] - points[j][1]));

                adj.get(i).add(new int[] { j, dist });
                adj.get(j).add(new int[] { i, dist });

            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        boolean visited[] = new boolean[points.length];

        pq.offer(new int[] { 0, 0 });
        int sum = 0;
        while (!pq.isEmpty()) {
            int arr[] = pq.poll();
            int dist = arr[0];
            int node = arr[1];
            if(visited[node])
            {
                continue;
            }
            visited[node] = true;

            sum += dist;

            for (int ad[] : adj.get(node)) {
                int n_dist = ad[1];
                int n_node = ad[0];
                if (!visited[n_node]) {
                    pq.offer(new int[] { n_dist, n_node });
                }

            }

        }

        return sum;
    }
}