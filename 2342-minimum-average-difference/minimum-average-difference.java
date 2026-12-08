class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // 1. Calculate the total sum of the array
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;
        
        // 2. Iterate through each split point
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            // Calculate rounded-down averages
            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Update if a strictly smaller difference is found
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                resultIndex = i;
            }
        }
        
        return resultIndex;
    }
}
