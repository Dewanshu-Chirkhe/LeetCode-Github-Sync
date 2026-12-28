class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;

        for(int i=0 ; i<n ; i++){
            double max = (double)nums[i];
            double min = (double)nums[i];

            for(int j=i ; j<n ; j++){
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);
                
                ans += (max / min);
            }
        }

        return ans;
    }
}