class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 0) return false;
        if(nums.length == 1) return true;

        int farest = 0 + nums[0];
        int i = 1;
        return solve( i , nums , farest);
    }


    private boolean solve(int i ,int nums[]  , int farest){
        
        if(i > farest){  // 2 > 4
            return false;
        }
       

        if(farest >= nums.length -1){
            return true;  
        }

        farest = Math.max(farest , i + nums[i]);

    
        return solve(i+1,nums,farest);

    }
}