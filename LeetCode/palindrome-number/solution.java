class Solution {
    public boolean isPalindrome(int x) {

        if(x < 0 || (x % 10 == 0 && x !=0)){
            return false;
        }

        
        int temp = x;
        int rev = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            // Check integer overflow before updating rev  
            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return false;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return false;
            }

            rev = rev * 10 + digit;

        }

        System.out.println(rev);
        
        return rev == temp ? true : false;

    }
}