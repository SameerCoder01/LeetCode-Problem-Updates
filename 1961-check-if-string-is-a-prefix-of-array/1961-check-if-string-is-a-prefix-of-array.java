class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder sb = new StringBuilder("");
        int k = 0;
        boolean ans = false;

        while(k < n){
            sb.append(words[k]);
            if(s.equals(sb.toString())){
                ans = true;
                break;
            }
            k++;
        }

        return ans;
    }
}