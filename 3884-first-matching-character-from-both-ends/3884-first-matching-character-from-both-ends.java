class Solution {
    public int firstMatchingIndex(String s) {

        int ans = -1;

        for(int i=0; i<s.length(); i++){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(s.length()-i-1);

            if(ch1 == ch2){
                ans = i;
                break;        
            }
        }

        return ans;
    }
}