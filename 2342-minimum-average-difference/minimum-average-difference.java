class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        long currSum = 0;
        int ans = 0;
        long min = Long.MAX_VALUE;

        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }
        for(int i = 0; i < n; i++){
            currSum += nums[i];
            totalSum -= nums[i];
        
            long temp = Math.abs(currSum / (i + 1) - totalSum / Math.max((n - i - 1), 1));
            
            if(min > temp){
                ans = i;
                min = temp;
            }
        }
        return ans;
    }
}