class Solution {
    public int findMirrorException(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        int ans = -1;

        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int ele : set){
            int rev = 0;

            int no = ele;

            while(no != 0){
                int d = no%10;
                rev = rev * 10 + d;
                no /= 10;
            }

            if(!set.contains(rev)){
                ans = ele;
                break;
            }
        }

        return ans;
    }
}