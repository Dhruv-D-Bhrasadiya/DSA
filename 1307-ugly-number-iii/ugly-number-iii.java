class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);
        long low = 1L;
        long high = 2000000000L;

        while(low < high){
            long mid = low + (high - low) / 2;
            if(countUgly(mid, a, b, c, ab, ac, bc, abc) >= n){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long ac, long bc, long abc){
        return (x / a) + (x / b) + (x / c) - (x / ab) - (x / ac) - (x / bc) + (x / abc);
    }

    private long lcm(long x, long y){
        return (x / gcd(x, y)) * y;
    }
    private long gcd(long x, long y){
        while(y != 0){
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}