class Solution {
    public long subArrayRanges(int[] nums) {
        long sum_range = 0;

        for(int i = 0; i<nums.length; i++){

            long max = Long.MIN_VALUE;
            long min = Long.MAX_VALUE;

            /* Aapka logic thoda sa miss kar raha hai : j loop ka har ek step (iteration) ek naya subarray banata hai, na ki poora j loop khatam hone par.
            
            Jab j loop poora chal jata hai, toh sirf woh aakhiri subarray banta hai jo i se shuru hokar array ke end (nums.length - 1) tak jata hai. Beech ke chhote subarrays miss ho jaate hain. */

            for(int j=i; j<nums.length; j++){
                if(nums[j] > max){
                    max = nums[j];
                }

                if(nums[j] < min){
                    min = nums[j];
                }

                sum_range += max-min;
            }

            
        }

        return sum_range;
    }
}