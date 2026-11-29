class Solution {   
    public int findMirrorException(int[] nums) {
        Set<Integer> s = new HashSet<Integer>();
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            s.add(nums[i]);
        }
        for(int i = 0; i < nums.length; i++){
            String sb = new StringBuilder(String.valueOf(nums[i])).reverse().toString();
            int n = Integer.valueOf(sb);
            if(!s.contains(n)){
                return nums[i];
            }
            
        }
        return -1;
    }
}