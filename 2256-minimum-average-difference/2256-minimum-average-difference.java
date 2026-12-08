class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] prefixsum = new long[n];
        long[] lastsum = new long[n];

        prefixsum[0] = nums[0];
        lastsum[n-1] = nums[n-1];


        for(int i=1; i<prefixsum.length; i++){
            prefixsum[i] = nums[i] + prefixsum[i-1];
        }

        for(int i=lastsum.length-1; i>=0; i--){
            if(i+1 == lastsum.length){
                lastsum[i] = nums[i];
            }else{
                lastsum[i] = nums[i] + lastsum[i+1];
            }
        }

        long avg_diff = Long.MAX_VALUE;

        int index = 0;

        for(int i=0; i<nums.length; i++){
            long front_avg = prefixsum[i]/(i+1);
            long last_avg = 0;
            if(n-i-1 == 0){
                last_avg = 0;
            }else{
                last_avg = lastsum[n-(n-i-1)]/(n-i-1);
            }

            long abs_diff = Math.abs(front_avg - last_avg);
            
            if(abs_diff < avg_diff){
                avg_diff = abs_diff;
                index = i;
            }

        }

        return index;

        

    }
}