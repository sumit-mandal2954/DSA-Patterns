class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int freeTime = Integer.MIN_VALUE;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            if (start >= freeTime) {
                freeTime = end;
                count++;
            }
        }
        return n-count;
    }
}