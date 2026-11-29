class Solution {
    public int countValidStrings(int n, int k) {
        long mod = 1000000007L;

        long ans = 1;

        for(int i=0; i<n; i++){
            if(i + k < n){
                ans = (ans*25) % mod;
            }else{
                ans = (ans*26)%mod;
            }
        }
        
        return (int)(ans);

        
    }
}