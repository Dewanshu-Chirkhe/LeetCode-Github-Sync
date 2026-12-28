class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long hi = 100000L;   
        long lo = -100000L;


        long orig1 = 1L * nums[n-1] * nums[n-2] * nums[n-3];
        long orig2 = 1L * nums[0] * nums[1] * nums[n-1];
        long best = Math.max(orig1, orig2);

        long repHi1 = hi * nums[n-1] * nums[n-2]; 
        long repHi2 = hi * nums[0] * nums[1];     
        long repHi3 = hi * nums[0] * nums[n-1];   

        long repLo1 = lo * nums[n-1] * nums[n-2];
        long repLo2 = lo * nums[0] * nums[1];
        long repLo3 = lo * nums[0] * nums[n-1];

        best = Math.max(best, Math.max(Math.max(repHi1, repHi2), repHi3));
        best = Math.max(best, Math.max(Math.max(repLo1, repLo2), repLo3));

        return best;
    }
}