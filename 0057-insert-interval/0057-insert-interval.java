class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> result = new ArrayList<>();
        int l = 0;

        while(l < intervals.length && intervals[l][1] < newInterval[0]){
            result.add(new int[]{intervals[l][0], intervals[l][1]});
            l++;
        }

        int minPoint = newInterval[0];
        int maxPoint = newInterval[1];

        while(l < intervals.length && intervals[l][0] <= newInterval[1]){
            minPoint = Math.min(minPoint, intervals[l][0]);
            maxPoint = Math.max(maxPoint, intervals[l][1]);
            l++;
        }

        result.add(new int[]{minPoint, maxPoint});
        while(l < intervals.length){
            result.add(new int[]{intervals[l][0], intervals[l][1]});
            l++;
        }

       int[][] arr = result.toArray(int[][]::new);
       return arr;
    }
}