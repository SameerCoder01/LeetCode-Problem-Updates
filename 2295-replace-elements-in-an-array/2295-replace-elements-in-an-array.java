class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }

        for(int i=0; i<operations.length; i++){

            int firstEle = operations[i][0];

            int idx = map.get(firstEle);

            int secEle = operations[i][1];

            nums[idx] = secEle;

            map.remove(firstEle);
            
            map.put(secEle,idx);
        }

        return nums;
    }
}