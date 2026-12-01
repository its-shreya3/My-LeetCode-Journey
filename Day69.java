class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lo = 1L;
        long hi = 2_000_000_000L;

        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = countUgly(mid, a, b, c, lcmAB, lcmBC, lcmAC, lcmABC);

            if (count >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return (int) lo;
    }

    private long countUgly(
            long x,
            long a,
            long b,
            long c,
            long lcmAB,
            long lcmBC,
            long lcmAC,
            long lcmABC) {
        return (x / a)
                + (x / b)
                + (x / c)
                - (x / lcmAB)
                - (x / lcmBC)
                - (x / lcmAC)
                + (x / lcmABC);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}
