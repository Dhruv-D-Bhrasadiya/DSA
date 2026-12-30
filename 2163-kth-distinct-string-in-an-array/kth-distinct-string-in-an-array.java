class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String, Integer> hm = new LinkedHashMap<>();

        for(String s : arr){
            hm.put(s, hm.getOrDefault(s, 0) + 1);
        }

        for(String s : arr){
            if(hm.get(s) == 1){
                k--;
                if(k == 0){
                    return s;
                }
            }
        }
        return new String();
    }
}