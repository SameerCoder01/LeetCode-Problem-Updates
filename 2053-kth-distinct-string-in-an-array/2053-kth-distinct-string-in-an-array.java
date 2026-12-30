class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(String s : arr){
            if(map.get(s) == 1){
                k--;

                if(k == 0){
                    return s;
                }
            }
        }

        return "";



/*

        StringBuilder sb = new StringBuilder(); // <--------------

        for(String key : map.keySet()){

            if(k == 0){
                break;
            }
            if(map.get(key) == 1){
                sb.setLength(0); // <--------------- Did this and so that every time extra space is not taken if pointed to a new String
                sb.append(key);
                k--;
            }
        }

        if(k > 0){
            return "";
        }else{
            return sb.toString();
        }


 */
    }
}