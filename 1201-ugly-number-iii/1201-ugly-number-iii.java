class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2000000000L;
        long ans = 0;
        
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(a, bc);
        
        while (low <= high) {
            long mid = low + (high - low) / 2;
            
            long count = (mid / a) + (mid / b) + (mid / c) 
                       - (mid / ab) - (mid / bc) - (mid / ac) 
                       + (mid / abc);
            
            if (count >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return (int) ans;
    }

    private long gcd(long x, long y) {
        while (y > 0) {
            long rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}
