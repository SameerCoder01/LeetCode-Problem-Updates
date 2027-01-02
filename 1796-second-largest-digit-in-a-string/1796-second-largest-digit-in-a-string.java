class Solution {
    public int secondHighest(String s) {

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<s.length(); i++){

            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = Integer.parseInt(ch + ""); // <------------
                if(!list.contains(digit)){
                    list.add(digit);
                }

            }

        }
        list.sort(Collections.reverseOrder());

        if(list.size() <= 1){
            return -1;
        }

        return list.get(1);
    }
}