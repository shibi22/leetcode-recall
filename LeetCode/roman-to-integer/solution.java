class Solution {
    public int romanToInt(String s) {
        
        int result = 0;
        HashMap<Character,Integer> pairs = new HashMap<>();
        pairs.put('I',1);
        pairs.put('V',5);
        pairs.put('X',10);
        pairs.put('L',50);
        pairs.put('C',100);
        pairs.put('D',500);
        pairs.put('M',1000);


        for(int i = 0 ; i < s.length()-1; i++ ){
            
            result = pairs.get(s.charAt(i)) >= pairs.get(s.charAt(i+1)) ? result + pairs.get(s.charAt(i)) : result - pairs.get(s.charAt(i));
        }

        result +=  pairs.get(s.charAt(s.length()-1));

    return result;

    }
}