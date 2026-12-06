class Solution {

    // Solving it Using Recursion :

    public double power(double base, long exp){

        if(exp == 0){
            return 1.0;
        }

        if(exp == 1){
            return base;
        }

        double half = power(base, exp/2);

        if(exp % 2 == 0){
            return half * half;
        }else{
            return half * half * base;
        }
    }
    public double myPow(double x, int n) {
        long exp = n;

        if(exp < 0){
            return 1.0/power(x,-exp);
        }

        return power(x,exp);
    }
}