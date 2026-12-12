class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int pm1 = Integer.MIN_VALUE;
        int pm2 = Integer.MIN_VALUE;
        int nm1 = Integer.MAX_VALUE;
        int nm2 = Integer.MAX_VALUE;

        for(int num : nums){
            if(num > pm1){
                pm2 = pm1;
                pm1 = num;
            }
            else if(num > pm2){
                pm2 = num;
            }
            if(num < nm1){
                nm2 = nm1;
                nm1 = num;
            }
            else if(num < nm2){
                nm2 = num;
            }
        }
        long a1 = (long)pm1 * pm2 * 100000;
        long a2 = (long)nm1 * nm2 * 100000;
        long a3 = (long)pm1 * nm1 * -100000;
        return a1 > a2 ? (a1 > a3 ? a1 : a3) : (a2 > a3 ? a2 : a3);
    }
}