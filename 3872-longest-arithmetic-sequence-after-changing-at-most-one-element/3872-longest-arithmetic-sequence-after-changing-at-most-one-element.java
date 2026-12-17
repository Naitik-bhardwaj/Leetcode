
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 && (long) nums[i] - nums[i - 1] ==
                    (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n && (long) nums[i + 1] - nums[i] ==
                    (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i] + 1);
            ans = Math.max(ans, right[i] + 1);

            if (i > 0) {
                long d = (long) nums[i] - nums[i - 1];

                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                    ans = Math.max(ans, left[i - 1] + 1);
                }

                if (i + 1 < n && (long) nums[i + 1] - nums[i] == d) {
                    ans = Math.max(ans, right[i] + 1);
                }
            }

            if (i > 0 && i + 1 < n) {
                long sum = (long) nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {
                    long d = sum / 2 - nums[i - 1];

                    int l = 1;
                    int r = 1;

                    if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }
            }

            if (i + 2 < n) {
                long d = (long) nums[i + 2] - nums[i];

                if (d % 2 == 0) {
                    long target = (long) nums[i] + d / 2;
                    if (i + 1 < n) {
                        ans = Math.max(ans, 3);
                    }
                }
            }
        }

        return Math.min(n, ans);
    }
}
