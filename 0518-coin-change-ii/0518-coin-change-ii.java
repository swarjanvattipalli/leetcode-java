class Solution {

    int f(int ind, int target, int[] coins, int[][] dp){
        if(ind == 0){
            return target%coins[ind]==0? 1 : 0;
        }

        if(dp[ind][target] != -1){
            return dp[ind][target];
        }

        int notTake = f(ind-1, target, coins, dp);
        int take = 0;
        if(coins[ind] <= target)
            take = f(ind, target-coins[ind], coins, dp);
        
        return dp[ind][target] = take + notTake;
    }
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int i=0;i<=amount;i++){
            dp[0][i] = i%coins[0] == 0 ? 1 : 0;
        }

        for(int i=1;i<coins.length;i++){
            for(int j=0;j<=amount;j++){
                int notTake = dp[i-1][j];
                int take = 0;
                if(coins[i] <= j)
                    take = dp[i][j-coins[i]];
        
                dp[i][j] = take + notTake;
            }
        }
        return dp[coins.length-1][amount];
    }
}