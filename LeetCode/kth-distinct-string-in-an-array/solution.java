class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        Map<String,Integer> map = new HashMap<>();

        for(String s : arr){
            if(map.containsKey(s)){
                map.put(s,map.get(s)+1);
            }
            else{
                map.put(s,1);
            }         
        }

        int count=0;
        for(int i = 0; i < arr.length; i++){

            if(map.get(arr[i]) == 1){
                count++;
            }

            if(count == k){
                return arr[i];
            }
        }

        return "";
    }
}