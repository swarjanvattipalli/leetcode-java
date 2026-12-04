class Solution {
    int lps(String s, String s1, int ind1, int ind2){
        if(ind1 < 0 || ind2 < 0){
            return 0;
        }

        if(s1.charAt(ind2) == s.charAt(ind1)){
            return 1+lps(s, s1, ind1-1, ind2-1);
        }

        return Math.max(
            lps(s, s1, ind1-1, ind2),lps(s, s1, ind1, ind2-1)
        );
    }
    public int longestPalindromeSubseq(String s) {
        StringBuilder sb = new StringBuilder(s);
        String s1 = sb.reverse().toString();
        int n = s.length();
        int[][] dp = new int[n+1][n+1];
        for(int i=0;i<=n;i++){
            dp[i][0] = 0;
            dp[0][i] = 0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(s.charAt(i-1) == s1.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[n][n];
    }
}