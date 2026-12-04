class Solution {

     public int[][] insert(int[][] intervals, int[] newInterval) {

        // add all interval before new interval

        int[][] result = new int[intervals.length + 1][];
        int resultSize = 0;

        int intervalCounter = 0;

        while(intervalCounter < intervals.length && newInterval[0] >
                intervals[intervalCounter][1]) {

            result[resultSize++] = intervals[intervalCounter];
            intervalCounter++;
        }


        // add all overalapping

        while(intervalCounter < intervals.length &&

                newInterval[1] >= intervals[intervalCounter][0]) {

            newInterval[0] = Math.min(intervals[intervalCounter][0], newInterval[0]);

            newInterval[1] = Math.max(intervals[intervalCounter][1], newInterval[1]);

            intervalCounter++;

        }

        result[resultSize++] = newInterval;


        while(intervalCounter < intervals.length) {
            result[resultSize++] = intervals[intervalCounter];
            intervalCounter++;
        }

        return resultSize == result.length ? result : Arrays.copyOf(result, resultSize);

    }
}
