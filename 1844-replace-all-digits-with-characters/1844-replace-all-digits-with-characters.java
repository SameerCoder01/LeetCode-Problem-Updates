class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for(int i=1; i<s.length(); i = i+2){

            char prev = s.charAt(i-1);

            // int shift_num = Integer.parseInt(String.valueOf(s.charAt(i)));
            int shift_num = s.charAt(i) - '0';

            char shifted = (char)(prev + shift_num);
            sb.setCharAt(i,shifted); // <-----------------------

        }

        return sb.toString();
    }
}