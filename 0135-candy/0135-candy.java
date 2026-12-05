class Solution {
    public int candy(int[] ratings) {
        int l = 1;
        int sum = 1;

        while(l < ratings.length){
            if(ratings[l] == ratings[l-1]){
                sum += 1;
                l++;
                continue;
            }

            int peak = 1;
            while(l < ratings.length && ratings[l-1] < ratings[l]){
                peak++;
                sum += peak;
                l++;
            }

            int down = 1;
            while(l < ratings.length && ratings[l-1] > ratings[l]){
                sum += down;
                down++;
                l++;
            }

            if(down > peak){
                sum += down - peak;
            }
        }

        return sum;
    }
}