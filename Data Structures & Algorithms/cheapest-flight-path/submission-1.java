class Solution {
    
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        int distance = bellmanFord(n, flights, src, k+1)[dst];

        if( distance == Integer.MAX_VALUE) {
            return - 1;
        }

        return distance;

    }


    public int[] bellmanFord(int n, int[][] edges, int src, int k) {

        int[] distances = new int[n];

        Arrays.fill(distances, Integer.MAX_VALUE);

        distances[src] = 0;

        for(int i=0; i<k;i++) {
            int[] temp = distances.clone();
            for(int[] edge : edges) {
                if(distances[edge[0]] != Integer.MAX_VALUE) {
                    temp[edge[1]] = Math.min(temp[edge[1]], (distances[edge[0]] + edge[2]));
                }
            }
            distances = temp;
        }

        return distances;
    }

}
