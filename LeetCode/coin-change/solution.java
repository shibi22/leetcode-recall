class Solution {
    public int coinChange(int[] coins, int amount) {

    int[] dp = new int[amount + 1];

    // 1. Initialize dp with an impossible value
    Arrays.fill(dp,amount+1);
     // 2. Base case
    dp[0]=0;

    // 3. Nested loops and transition
    for(int i =1; i <= amount; i++){

        
            for(int coin : coins){
                    if(i >= coin){
                    dp[i] = Math.min(dp[i],dp[i-coin]+1);
                 }
             }
        
            }

    // 4. Return the answer
     return dp[amount] == amount+1 ? -1 : dp[amount];

    }
}