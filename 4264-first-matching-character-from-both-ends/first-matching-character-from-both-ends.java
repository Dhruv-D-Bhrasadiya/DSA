class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int j = n - 1;

        for(int i = 0; i <= n / 2; i++){
            if(s.charAt(i) == s.charAt(j--)){
                return i;
            }
        }

        return -1;
    }
}