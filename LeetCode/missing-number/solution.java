class Solution {
    public int missingNumber(int[] nums) {

        int originalSum = 0;
        int calculatedSum = 0;
        for(int i = 0; i <=nums.length; i++){
            originalSum += i;
           
        }

        for(int i = 0; i < nums.length; i++){
             calculatedSum += nums[i];
        }

        return originalSum - calculatedSum ;
    }
}