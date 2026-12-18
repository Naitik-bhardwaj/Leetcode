import java.util.*;

class Solution {
    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    class LiChao {
        long[] xs;
        Line[] tree;
        int n;

        LiChao(long[] xs) {
            this.xs = xs;
            this.n = xs.length;
            this.tree = new Line[4 * n];
        }

        void add(Line line) {
            insert(1, 0, n - 1, line);
        }

        void insert(int node, int l, int r, Line line) {
            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            boolean left = line.get(xs[l]) < tree[node].get(xs[l]);
            boolean middle = line.get(xs[mid]) < tree[node].get(xs[mid]);

            if (middle) {
                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if (l == r) return;

            if (left != middle) {
                insert(node * 2, l, mid, line);
            } else {
                insert(node * 2 + 1, mid + 1, r, line);
            }
        }

        long query(long x) {
            int idx = Arrays.binarySearch(xs, x);
            return query(1, 0, n - 1, idx, x);
        }

        long query(int node, int l, int r, int idx, long x) {
            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].get(x);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (idx <= mid) {
                ans = Math.min(ans, query(node * 2, l, mid, idx, x));
            } else {
                ans = Math.min(ans, query(node * 2 + 1, mid + 1, r, idx, x));
            }

            return ans;
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            p[i] = p[i - 1] + nums[i - 1];
            c[i] = c[i - 1] + cost[i - 1];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int i = 1; i <= n; i++) {
            long[] xs = new long[n - i + 1];

            for (int r = i; r <= n; r++) {
                xs[r - i] = p[r] + (long) k * i;
            }

            long[] sorted = xs.clone();
            Arrays.sort(sorted);

            int size = 0;
            for (long x : sorted) {
                if (size == 0 || sorted[size - 1] != x) {
                    sorted[size++] = x;
                }
            }

            long[] coords = Arrays.copyOf(sorted, size);
            LiChao lichao = new LiChao(coords);

            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            for (int r = i; r <= n; r++) {
                int j = r - 1;

                if (prev[j] != INF) {
                    lichao.add(new Line(-c[j], prev[j]));
                }

                long x = p[r] + (long) k * i;
                long best = lichao.query(x);

                curr[r] = x * c[r] + best;
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}