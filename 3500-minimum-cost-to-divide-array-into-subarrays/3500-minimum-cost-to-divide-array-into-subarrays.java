
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];
        long[] dp = new long[n + 1];

        LiChaoTree cht = new LiChaoTree(0, prefixNums[n]);
        cht.addLine(new Line(0, 0));

        for (int r = 1; r <= n; r++) {
            long x = prefixNums[r];
            long best = cht.query(x);

            long extraCutCost = r == n ? 0 : (long) k * (totalCost - prefixCost[r]);
            dp[r] = prefixNums[r] * prefixCost[r] + best + extraCutCost;

            cht.addLine(new Line(-prefixCost[r], dp[r]));
        }

        return dp[n] + (long) k * totalCost;
    }

    static class Line {
        long m;
        long b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long value(long x) {
            return m * x + b;
        }
    }

    static class Node {
        Line line;
        Node left;
        Node right;
    }

    static class LiChaoTree {
        private final long leftBound;
        private final long rightBound;
        private final Node root = new Node();
        private static final long INF = Long.MAX_VALUE / 4;

        LiChaoTree(long leftBound, long rightBound) {
            this.leftBound = leftBound;
            this.rightBound = rightBound;
        }

        void addLine(Line newLine) {
            addLine(root, leftBound, rightBound, newLine);
        }

        private void addLine(Node node, long l, long r, Line newLine) {
            if (node.line == null) {
                node.line = newLine;
                return;
            }

            long mid = l + (r - l) / 2;

            boolean leftBetter = newLine.value(l) < node.line.value(l);
            boolean midBetter = newLine.value(mid) < node.line.value(mid);

            if (midBetter) {
                Line temp = node.line;
                node.line = newLine;
                newLine = temp;
            }

            if (l == r) 
                return;
            if (leftBetter != midBetter) {
                if (node.left == null) 
                    node.left = new Node();
                addLine(node.left, l, mid, newLine);
            } else {
                if (node.right == null) 
                    node.right = new Node();
                addLine(node.right, mid + 1, r, newLine);
            }
        }

        long query(long x) {
            return query(root, leftBound, rightBound, x);
        }
        private long query(Node node, long l, long r, long x) {
            if (node == null) 
                return INF;
            long result = node.line == null ? INF : node.line.value(x);
            if (l == r) 
                return result;

            long mid = l + (r - l) / 2;

            if (x <= mid) 
                return Math.min(result, query(node.left, l, mid, x));
            else 
                return Math.min(result, query(node.right, mid + 1, r, x));
        }
    }
}