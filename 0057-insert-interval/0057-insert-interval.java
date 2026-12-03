class Solution {
    public int[][] insert(int[][] interval, int[] newInterval) {
        int l = 0;
        int n = interval.length;
        List<int[]> list = new ArrayList<>();
        while(l < n && interval[l][1] < newInterval[0]){
            list.add(new int[]{interval[l][0], interval[l][1]});
            l++;
        }

        int min = newInterval[0];
        int max = newInterval[1];
        while(l < n && interval[l][0] <= newInterval[1]){
            min = Math.min(interval[l][0], min);
            max = Math.max(interval[l][1], max);
            l++;
        }
        list.add(new int[]{min, max});

        while(l < n){
            list.add(new int[]{interval[l][0], interval[l][1]});
            l++;
        }

        int[][] result = new int[list.size()][2];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }

        return result;
    }
}