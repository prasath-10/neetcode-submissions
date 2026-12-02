class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int currmax = 0 , max = nums[0] , currmin = 0 , min = nums[0] , total = 0;
        for(int  i = 0 ; i < nums.length ; i++)
        {
            total = total + nums[i];
            currmax = Math.max(currmax + nums[i] , nums[i]);
            max = Math.max(max , currmax);
            currmin = Math.min(currmin + nums[i] , nums[i]);
            min = Math.min(min , currmin);
        } 
        // System.out.println(max);
        // System.out.println(min);
        return max > 0 ? Math.max(max, total - min) : max;
    }
}