class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        if(map.size() == k){
            return 0;
        }

        List<Integer> freq_values = new ArrayList<>(map.values());

        Collections.sort(freq_values);

        int deletions = 0;


        for(int i=0; i<freq_values.size()-k; i++){ // (freq_values.size() - k) distinct characters hone chahiye
            deletions += freq_values.get(i);
        }

        return deletions;
    }
}