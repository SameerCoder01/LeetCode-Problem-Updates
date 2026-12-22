class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> set = new HashSet<>();
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        
        for(int i = 0; i<s.length(); i++){
            set.add(s.charAt(i));
        }

        if(set.size() <= k){
            return 0;
        }else{
            int diff = set.size() - k;
            int count_del = 0;

            
            
            while(diff-- > 0){
                int min = Integer.MAX_VALUE;
                char chc = s.charAt(0);
                
                for(char ch : map.keySet()){
                    if(map.get(ch) < min){
                        min = map.get(ch);
                        chc = ch;
                        
                    }
                }
                count_del += min;
                map.remove(chc);
            }
            return count_del;
        }
    }
}