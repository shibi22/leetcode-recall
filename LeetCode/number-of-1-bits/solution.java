class Solution {
    public int hammingWeight(int n) {
        

        int num = 1;
        int count = 0;
        while(n > 0){
            
            int digit = n & num;

            if(digit == 1){
                count++;
            }

            n = n >> 1 ;
        }

        return count;
    }
}