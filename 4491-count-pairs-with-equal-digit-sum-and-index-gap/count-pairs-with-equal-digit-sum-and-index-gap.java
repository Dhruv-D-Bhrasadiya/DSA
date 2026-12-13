class Solution {
    public long countPairs(int[] nums, int d) {
        Map<Integer, Integer> hm = new HashMap<>();
        
        long ans = 0;
        for(int i = d; i < nums.length; i++){
            int ls = getDigitSum(nums[i - d]);
            hm.put(ls, hm.getOrDefault(ls, 0) + 1);
            
            int rs = getDigitSum(nums[i]);
            ans += hm.getOrDefault(rs, 0);
        }
        return ans;
    }
    public int getDigitSum(int num){
        int ans = 0;
        while(num > 0){
            ans += num % 10;
            num /= 10;
        }
        
        return ans;
    }
}