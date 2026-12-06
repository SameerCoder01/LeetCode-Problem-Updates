class Solution {

    // Solving it using Recursion :

    public int fun(int rev, int num){
        if(num == 0){
            return rev;
        }

        int digit = num % 10;

        if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
            return 0;
        }
        if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
            return 0;
        }

        rev = rev*10 + digit;
        rev = fun(rev,num/10);

        return rev;
        
        
    }
    public int reverse(int x) {

        int n = Math.abs(x);
        
        int ans = fun(0,n);

        if(x < 0){
            return ans*-1;
        }

        return ans;

    }
}