class Solution {
    public int secondHighest(String str) {
        int f = -1;
        int s = -1;
        for(char ch : str.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                int d = ch - '0';
                if(d > f){
                    s = f;
                    f = d;
                }
                else if(d < f && d > s) {
                    s = d;
                }
            }
        }
        return s;
    }
}