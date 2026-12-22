class Solution {
    public int numDecodings(String s) {

        int[] memo = new int[s.length()];
        Arrays.fill(memo,-1);
        return decode(0 , s , memo);
    }

    private int decode(int index , String s , int[] memo){
        if(index == s.length()){
            return 1;
        }
        if(s.charAt(index) == '0'){
           return 0; 
        }

        if(memo[index] != -1){
            return memo[index];
        }

        int ways = 0;
        ways+= decode(index+1 ,s ,memo);

        if(index +1 < s.length()){
            int num = Integer.parseInt(
                s.substring(index , index+2));

            if(num >= 10 && num <= 26){
                   ways+=decode(index+2, s , memo);
            }

        }

        memo[index] = ways;

        return ways;
        
    }
}