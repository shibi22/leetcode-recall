class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int balanace = target - nums[i];
            System.out.println(balanace);
            if(map.containsKey(balanace)){
                return new int[] {i , map.get(balanace)};
            }

            else{
                map.put(nums[i],i);
            }
        }

        return new int[] {0,0};
    }
}