class Solution {
    long lab, lbc, lac, labc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        lab = lcm(a,b);
        lbc = lcm(b,c);
        lac = lcm(a,c);
        labc = lcm(lab, c);

        long l = 1, r = 2000000000L;

        while(l < r) {
            long mid = l + (r - l)/2;
            if(countUgly(mid, a, b, c) >= n) r = mid;
            else l = mid + 1;
        }

        return (int)l;
    }

    private long countUgly(long x, int a, int b, int c) {
        return x/a + x/b + x/c - x/lab - x/lbc - x/lac + x/labc;
    }

    private long lcm(long a, long b) {
        return (a/ gcd(a,b)) * b;
    }

    private long gcd(long a, long b) {
        while(b != 0) {
            long temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }
}