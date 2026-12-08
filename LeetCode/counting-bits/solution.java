class Solution {
    public int[] countBits(int n) {
        
        int[] result = new int[n+1];

        for(int i = 0 ; i <= n; i++){

            int num = i;
            if(i % 2 == 0){
                
                num = result[num / 2];
            }
            else{
                num = result[i / 2] + (num % 2);
            }

           result[i] =  num;
        
        }

        return result;
    }
}