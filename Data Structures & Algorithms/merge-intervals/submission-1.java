class Solution {
    public int[][] merge(int[][] intervals) {


        List<int[]> result = new ArrayList<>();


        // build event map

        Map<Integer, int[]> events = new TreeMap<>();

        for(int[] interval:intervals) {
            events.putIfAbsent(interval[0], new int[2]);
            events.get(interval[0])[0]++;
            events.putIfAbsent(interval[1], new int[2]);
            events.get(interval[1])[1]++;
        }

        // Now iterate the TreeMap

        int active = 0;
        int previousActive = 0;
        int start = 0;
        int end = 0;

        for(Map.Entry<Integer, int[]> entry : events.entrySet()) {
            // process start
            active = active + entry.getValue()[0];

            if(previousActive == 0 && active > 0) {
                start = entry.getKey();
            }

            previousActive = active;

            // process end

            active = active - entry.getValue()[1];

            if(previousActive > 0 && active == 0) {
                end = entry.getKey();
                result.add(new int[]{start, end});
            }

            previousActive = active;

        }

        return result.toArray(new int[0][]);

    }

}
