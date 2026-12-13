class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for(int i=1; i<s.length(); i = i+2){

            char prev = s.charAt(i-1);

            int num = Integer.parseInt(String.valueOf(s.charAt(i)));
            char shifted = (char)(prev + num);
            sb.setCharAt(i,shifted); // <-----------------------

        }

        return sb.toString();
    }
}