class Solution {
    Map<Integer, Integer> hm = new HashMap<>();
    
    public int minOperations(int[] nums) {
        int n = nums.length;
        int count = 0;

        for(int i = 0; i < n / 2; i++){
            if(union(nums[i], nums[n - i - 1])){
                count++;
            }
        }
        return count;
    }
    private int find(int x){
        hm.putIfAbsent(x, x);
        if(hm.get(x) != x){
            hm.put(x, find(hm.get(x)));
        }
        return hm.get(x);
    }
    
    private boolean union(int x, int y){
        int x1 = find(x);
        int y1 = find(y);
        if(x1 == y1){
            return false;
        }
        hm.put(x1, y1);
        return true;
    }
}