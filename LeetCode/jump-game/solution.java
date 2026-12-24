class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 0) return false;
        if(nums.length == 1) return true;

        int farest = 0 ;
        return solve(nums , farest);
    }


    private boolean solve(int nums[] ,int farest){

        farest = nums[0];
        
        for(int i = 1 ; i < nums.length; i++){
            
              if(i > farest){  
                    return false;
                 }
       
                if(farest >= nums.length -1){
                    return true;  
                 }

                 farest = Math.max(farest , i + nums[i]);
        }
    
        return false;

    }
}