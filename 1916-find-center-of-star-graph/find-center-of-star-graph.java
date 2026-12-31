class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < n; i++){
            int num1 = edges[i][0];
            int num2 = edges[i][1];
            hm.put(num1, hm.getOrDefault(num1, 0) + 1);
            hm.put(num2, hm.getOrDefault(num2, 0) + 1);
            if(hm.get(num1) == n){
                return num1;
            }
            if(hm.get(num2) == n){
                return num2;
            }
        }
        return -1;
    }
}