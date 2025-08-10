package sharu;

import java.util.*;

public class Solution {
    static int[][] grid;
    static int N, M, ans = 0;
    static int[][][] L = {{{0, 0}, {1, 0}, {1, 1}}, {{0, 0}, {1, 0}, {1, -1}}, {{0, 0}, {0, 1}, {1, 1}}, {{0, 0}, {0, 1}, {1, 0}}};

    public static int solve(int n, int m) {
        N = n;
        M = m;
        if ((N * M) % 3 != 0) return 0;
        grid = new int[N][M];
        ans = 0;
        backtrack();
        return ans;
    }

    static void backtrack() {
        int[] p = findEmpty();
        if (p == null) {
            ans++;
            return;
        }
        int r = p[0], c = p[1];
        for (int[][] sh : L) {
            if (canPlace(r, c, sh)) {
                place(r, c, sh, 1);
                backtrack();
                place(r, c, sh, 0);
            }
        }
    }

    static int[] findEmpty() {
        for (int i = 0; i < N; i++) for (int j = 0; j < M; j++) if (grid[i][j] == 0) return new int[]{i, j};
        return null;
    }

    static boolean canPlace(int r, int c, int[][] s) {
        for (int[] o : s) {
            int nr = r + o[0], nc = c + o[1];
            if (nr < 0 || nr >= N || nc < 0 || nc >= M || grid[nr][nc] != 0) return false;
        }
        return true;
    }

    static void place(int r, int c, int[][] s, int v) {
        for (int[] o : s) grid[r + o[0]][c + o[1]] = v;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = Integer.parseInt(s.nextLine().trim());
        int m = Integer.parseInt(s.nextLine().trim());
        System.out.println(solve(n, m));
    }
}
