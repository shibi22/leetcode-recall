class Solution {

    public int fib(int n) {
    
        if(n <= 1)  return n;

        // int past = 0;
        // int prev = 1;
        // int current = 0;

        // for(int i =2; i <=n; i++){

        //     current = past + prev;
        //     past = prev;
        //     prev = current;
        // }
       
        return fib(n-1) + fib(n-2) ;
    }
}