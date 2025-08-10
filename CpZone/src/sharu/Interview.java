package sharu;

import java.util.*;

public class Interview {


    static class Point {
        long x, y;

        public Point(long x, long y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y); // clean and robust in Java 7+
        }
    }

    public static long calc(int N, int M, int K, List<Long> dx, List<Long> dy, List<Long> X, List<Long> Y) {
        final long MOD = 998244353;

        // Set of forbidden zones
        Set<Point> forbidden = new HashSet<>();
        for (int i = 0; i < M; i++) {
            forbidden.add(new Point(X.get(i), Y.get(i)));
        }

        // DP map: from coordinates to number of ways
        Map<Point, Long> current_dp = new HashMap<>();
        Point start = new Point(0, 0);
        if (forbidden.contains(start)) return 0;
        current_dp.put(start, 1L);

        for (int step = 0; step < N; step++) {
            Map<Point, Long> next_dp = new HashMap<>();

            for (Map.Entry<Point, Long> entry : current_dp.entrySet()) {
                Point p = entry.getKey();
                long count = entry.getValue();

                for (int i = 0; i < K; i++) {
                    Point next = new Point(p.x + dx.get(i), p.y + dy.get(i));
                    if (forbidden.contains(next)) continue;

                    next_dp.put(next, (next_dp.getOrDefault(next, 0L) + count) % MOD);
                }
            }

            if (next_dp.isEmpty()) return 0;
            current_dp = next_dp;
        }

        // Sum all possible end positions
        long result = 0;
        for (long count : current_dp.values()) {
            result = (result + count) % MOD;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int N = Integer.parseInt(scan.nextLine().trim());
        int M = Integer.parseInt(scan.nextLine().trim());
        int K = Integer.parseInt(scan.nextLine().trim());

        List<Long> dx = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            dx.add(Long.parseLong(scan.nextLine().trim()));
        }

        List<Long> dy = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            dy.add(Long.parseLong(scan.nextLine().trim()));
        }

        List<Long> X = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            X.add(Long.parseLong(scan.nextLine().trim()));
        }

        List<Long> Y = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            Y.add(Long.parseLong(scan.nextLine().trim()));
        }

        long result = calc(N, M, K, dx, dy, X, Y);
        System.out.println(result);

        scan.close();
    }
}
