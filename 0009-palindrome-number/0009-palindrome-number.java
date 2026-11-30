class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        int reverse = 0;
        int duplicate = x;
        while(x != 0){

            reverse = reverse * 10 + x%10;
            x = x/10;
        }
        if(duplicate == reverse)
            return true;
        else
            return false;
        
    }
}