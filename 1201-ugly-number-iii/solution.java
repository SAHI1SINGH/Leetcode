// 0 ms | 41.9 MB
class Solution {

    // Calculate GCD using the Euclidean algorithm
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Calculate LCM without unnecessary multiplication
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        // Calculate LCMs to avoid counting duplicates
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        // Binary search boundaries
        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {

            // Find the middle number
            long mid = left + (right - left) / 2;

            // Count ugly numbers <= mid using inclusion-exclusion
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                // Enough ugly numbers exist, search for a smaller answer
                right = mid;
            } else {
                // Not enough ugly numbers, search for a larger answer
                left = mid + 1;
            }
        }

        // left is the smallest number containing at least n ugly numbers
        return (int) left;
    }
}