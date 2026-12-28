class Solution {
    public long subArrayRanges(int[] nums) {
        // int n = nums.length;
        // long answer = 0;

        // for (int left = 0; left < n; ++left) {
        //     int minVal = nums[left], maxVal = nums[left];
        //     for (int right = left; right < n; ++right) {
        //         minVal = Math.min(minVal, nums[right]);
        //         maxVal = Math.max(maxVal, nums[right]);
        //         answer += maxVal - minVal;
        //     }
        // }
        // return answer;
        int n = nums.length;
        long ans = 0;

        for(int i=0 ; i<n ; i++){
            int largest = nums[i];
            int smallest = nums[i];

            for(int j=i ; j<n ; j++){
                largest = Math.max(largest, nums[j]);
                smallest = Math.min(smallest, nums[j]);

                // System.out.println(largest - smallest);
                ans += largest - smallest;
            }
        }
    
        return ans;
    }
}