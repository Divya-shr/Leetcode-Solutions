class Solution {
    Integer[][][] dp;
    int MOD = 1000000007;
    public int solve(int n, int A, int L){
        if(n<=0){
            if(A<2 && L<3) return 1;
            else return 0;
        }

        if(dp[n][A][L]!=null) return dp[n][A][L];

        long ways = 0;
        ways = (ways + solve(n-1, A, 0)) % MOD; // present
        if(A<1){ // absent
            ways = (ways + solve(n-1, A+1, 0)) % MOD;
        }
        if(L<2){ // late
            ways = (ways + solve(n-1, A, L+1)) % MOD;
        }

        return dp[n][A][L] = (int)ways;
    }
    public int checkRecord(int n) {
        // dp = new Integer[n+1][3][4];
        // return solve(n, 0, 0); // A, L, P


        // Tabulation - 
        int[][][] dp = new int[n+1][3][4];
        for(int A=0; A<2; A++){
            for(int L=0; L<3; L++){
                dp[0][A][L] = 1;
            }
        }
        dp[0][2][3] = 0;


        for(int i=1; i<=n; i++){
            for(int A=1; A>=0; A--){
                for(int L=2; L>=0; L--){

                    long ways = 0;
                    ways = (ways + dp[i-1][A][0]) % MOD; // present
                    if(A<1){ // absent
                        ways = (ways + dp[i-1][A+1][0]) % MOD;
                    }
                    if(L<2){ // late
                        ways = (ways + dp[i-1][A][L+1]) % MOD;
                    }

                    dp[i][A][L] = (int)ways;
                }
            }
        }
        return dp[n][0][0];
    }
}