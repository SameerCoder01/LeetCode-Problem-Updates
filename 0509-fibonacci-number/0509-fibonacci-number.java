class Solution {

    // Solving it using recursion : 

    // public int fibonacci(int num){
    //     if(num == 0) return 0;
    //     if(num == 1) return 1;

    //     return fibonacci(num-1) + fibonacci(num-2);
    // }
    public int fib(int n) {

        if(n == 0) return 0;
        if(n == 1) return 1;
        

        return fib(n-1) + fib(n-2);
    }
}