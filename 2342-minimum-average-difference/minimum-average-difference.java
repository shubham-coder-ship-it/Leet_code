class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate the total sum of the array
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            // Average of the first i + 1 elements
            long leftAvg = leftSum / (i + 1);
            
            // Average of the remaining n - i - 1 elements (0 if none remain)
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less (<) ensures we keep the smallest index in case of a tie
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                resultIndex = i;
            }
        }
        
        return resultIndex;
    }
}
