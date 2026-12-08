class Solution {
     public int networkDelayTime(int[][] times, int n, int k) {
        int[] visited = new int[n];
        int[] distance = new int[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[k-1] = 0;

        dfs(times, n, k, visited, distance);

        int max = Integer.MIN_VALUE;

        for(int d : distance) {
            if(d == Integer.MAX_VALUE) {
                return -1;
            }

            max = Math.max(max, d);
        }

        return max;

    }



    void dfs(int[][] times, int n, int k, int[] visited, int[] distance) {


        if(visited[k-1] == 1) {
            return;
        }

        // go to neighbours of k

        for(int[] time : times) {
            if(time[0] == k) {

                if(distance[time[1]-1] > distance[k-1] + time[2]) {
                    distance[time[1]-1] = distance[k-1] + time[2];
                    visited[k-1] = 1;
                    dfs(times, n, time[1], visited, distance);
                }
            }
        }

        visited[k-1] = 0;

    }
}
