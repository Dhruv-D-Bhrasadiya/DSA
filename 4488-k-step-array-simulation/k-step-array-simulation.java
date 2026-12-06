class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] updated = Arrays.copyOf(nums, n);
        while(k > 0){
            for(int i = 0; i < n; i++){
                if(i > 0 && nums[i] > nums[i - 1]){
                    updated[i]++;
                }
                if(i < n - 1 && nums[i] <= nums[i + 1]){
                    updated[i]--;
                }
            }
            k--;
            nums = Arrays.copyOf(updated, n);
        }

        return updated;
    }
}