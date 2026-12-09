class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = sub.length();
        int m = s.length();

        // boolean[] arr = new boolean[n];

        Map<Character, HashSet<Character>> map = new HashMap<>();

        for(int i=0; i<mappings.length; i++){
            char oldChar = mappings[i][0];
            char newChar = mappings[i][1];

            // Agr old character pehli baar aa rha hai to uske liye ek khali set banana hoga
            if(!map.containsKey(oldChar)){
                map.put(oldChar,new HashSet<>());
            }

            map.get(oldChar).add(newChar);

        }

        for(int i=0; i<=m-n; i++){

            StringBuilder sb = new StringBuilder();

            sb.append(s,i,i+n); // yha i+n ki jagah n+1 likh diya tha, n+1 to fixed length hp jayega jiski wajah se IOOBound error aayega
            
            boolean matched = true;

            if(sb.toString().equals(sub)){
                return true;
            }

            for(int j=0; j<n; j++){
                if(sub.charAt(j) == sb.charAt(j)){
                    continue;
                }else{
                    HashSet<Character> replacements = map.get(sub.charAt(j));
                    if(replacements == null || !replacements.contains(sb.charAt(j))){
                        matched = false;
                        break;
                    }
                }
            }

            if(matched){
                return true;
            }
        }

        return false;

    }
}