class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[100];

        for(int i=1; i<=bulbs.size(); i++){
            int no = bulbs.get(i-1)-1;

            if(arr[no] == 0){
                arr[no] = 1;
            }else{
                arr[no] = 0;
            }
        }

        List<Integer> list = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 1){
                list.add(i+1);
            }
        }

        return list;
    }
}