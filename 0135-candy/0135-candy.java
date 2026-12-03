class Solution {
  public int candy(int[] ratings) {
    // int l = 1;
    // int sum = 1;

    // while(l < ratings.length){
    //     if(ratings[l] == ratings[l-1]){
    //         sum += 1;
    //         l++;
    //         continue;
    //     }

    //     int peak = 1;
    //     while(l < ratings.length && ratings[l] > ratings[l-1]){
    //         peak += 1;
    //         sum += peak;
    //         l++;
    //     }
    //     int down = 1;
    //     while(l < ratings.length && ratings[l] < ratings[l-1]){
    //         sum += down;
    //         down += 1;
    //         l++;
    //     }

    //     if(down > peak){
    //         sum += down - peak;
    //     }
    // }

    // return sum;

    int n = ratings.length;
    int[] l = new int[n];
    int[] r = new int[n];
    Arrays.fill(l, 1);
    Arrays.fill(r, 1);

    for(int i=1;i<n;i++){
        if(ratings[i] > ratings[i-1]){
            l[i] = l[i-1]+1;
        }
    }

    for(int i=n-2;i>=0;i--){
        if(ratings[i] > ratings[i+1]){
            r[i] = r[i+1]+1;
        }
    }

    int sum = 0;
    for(int i=0;i<n;i++){
        sum += Math.max(l[i], r[i]);
    }

    return sum;
  }
}