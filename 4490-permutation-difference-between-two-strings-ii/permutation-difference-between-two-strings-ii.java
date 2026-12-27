class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        Deque<Integer>[] pos = new ArrayDeque[26];
        long ans = 0;

        for(int i = 0; i < 26; i++){
            pos[i] = new ArrayDeque<>();
        }

        for(int i = 0; i < n; i++){
            pos[s.charAt(i) - 'a'].addLast(i);
        }
        
        for(int i = 0; i < n; i++){
            int idx = pos[t.charAt(i) - 'a'].removeFirst();
            ans += Math.abs(idx - i);
        }
        return ans;
    }
}