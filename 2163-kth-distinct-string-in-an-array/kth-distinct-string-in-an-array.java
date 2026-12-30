class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, List<Integer>> hm = new HashMap<>();

        for(int i = 0; i < n; i++){
            List<Integer> l = hm.getOrDefault(arr[i], new ArrayList<>()); 
            l.add(i);
            hm.put(arr[i], l);
        }
        for(int i = 0; i < n; i++){
            List<Integer> l = hm.get(arr[i]); 
            if(l.size() == 1){
                k--;
                if(k == 0){
                    return arr[i];
                }
            }
        }
        return new String();
    }
}