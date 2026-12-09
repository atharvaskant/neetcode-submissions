class Solution {

    // har point k bich manhattan
    // then sorting on cost [cost, i, j]
    // then pick edge with least cost - PriorityQueue
    // union find
    // stop when n-1 siccessful unions
    // add cost

    int[] parent;

    public int minCostConnectPoints(int[][] points) {
        parent = new int[points.length];
        for (int i=0; i<parent.length;i++) {
            parent[i] = i;
        }
        int totalCost = 0;
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(x -> x[0]));
        for(int i=0;i<points.length;i++) {
            for(int j=i+1;j<points.length;j++) {
                int distance = manhattan(points[i], points[j]);
                queue.offer(new int[]{distance, i,j});
            }
        }

        int p = 0;

        while(p < points.length - 1) { // rukna hai n- 1 pe
            int[] edge = queue.poll();
            if(union(edge[1], edge[2])) {
                totalCost = totalCost + edge[0];
                p++;
            }
        }

        return totalCost;
    }




    int manhattan(int[] p1, int[] p2 ) {
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }

    boolean union(int x, int y) {


        int repx = find(x);
        int repy = find(y);

        if(repx != repy) {
            parent[repy] = repx;
            return true;
        }
        return false;
    }

    int find(int value) {
        if(value == parent[value]) {
            return value;
        }

        return find(parent[value]);
    }
}
