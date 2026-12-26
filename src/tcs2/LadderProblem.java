package tcs2;

import java.util.*;
import java.io.*;

public class LadderProblem {
    static int M, N, K;
    static char[][] g;
    static boolean free(int r, int c) {
        return r >= 0 && c >= 0 && r < M && c < N && g[r][c] != 'B';
    }

    static boolean squareFree(int a, int b) {
        for (int i = a; i < a + K; i++)
            for (int j = b; j < b + K; j++)
                if (!free(i, j)) return false;
        return true;
    }

    // orientation 0 = horizontal, 1 = vertical; (r,c) = top-left cell
    static boolean valid(int r, int c, int o) {
        for (int i = 0; i < K; i++) {
            int rr = o == 0 ? r : r + i;
            int cc = o == 0 ? c + i : c;
            if (!free(rr, cc)) return false;
        }
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder all = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) all.append(line).append(' ');
        StringTokenizer st = new StringTokenizer(all.toString());
        if (!st.hasMoreTokens()) { System.out.print("Impossible"); return; }
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        StringBuilder chars = new StringBuilder();
        while (st.hasMoreTokens()) chars.append(st.nextToken());
        if (M <= 0 || N <= 0 || chars.length() < M * N) {
            System.out.print("Impossible");
            return;
        }
        g = new char[M][N];
        int idx = 0;
        for (int i = 0; i < M; i++)
            for (int j = 0; j < N; j++) g[i][j] = chars.charAt(idx++);

        int[] s = find('l'), t = find('L');
        if (s == null || t == null) { System.out.print("Impossible"); return; }
        K = s[2];

        boolean[][][] vis = new boolean[M][N][2];
        Deque<int[]> q = new ArrayDeque<>();
        vis[s[0]][s[1]][s[3]] = true;
        q.add(new int[]{s[0], s[1], s[3], 0});
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], o = cur[2], d = cur[3];
            if (r == t[0] && c == t[1] && o == t[3]) {
                System.out.print(d);
                return;
            }
            // moves
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr < 0 || nc < 0 || nr >= M || nc >= N) continue;
                if (valid(nr, nc, o) && !vis[nr][nc][o]) {
                    vis[nr][nc][o] = true;
                    q.add(new int[]{nr, nc, o, d + 1});
                }
            }
            // rotations
            List<int[]> next = new ArrayList<>();
            if (o == 0) {
                int[] as = {r, r - K + 1};
                for (int a : as) {
                    if (a < 0 || c < 0 || a + K > M || c + K > N) continue;
                    if (!squareFree(a, c)) continue;
                    next.add(new int[]{a, c, 1});
                    next.add(new int[]{a, c + K - 1, 1});
                }
            } else {
                int[] bs = {c, c - K + 1};
                for (int b : bs) {
                    if (b < 0 || r < 0 || r + K > M || b + K > N) continue;
                    if (!squareFree(r, b)) continue;
                    next.add(new int[]{r, b, 0});
                    next.add(new int[]{r + K - 1, b, 0});
                }
            }
            for (int[] n : next) {
                if (!vis[n[0]][n[1]][n[2]]) {
                    vis[n[0]][n[1]][n[2]] = true;
                    q.add(new int[]{n[0], n[1], n[2], d + 1});
                }
            }
        }
        System.out.print("Impossible");
    }

    // returns {topRow, leftCol, length, orientation}
    static int[] find(char ch) {
        int minR = Integer.MAX_VALUE, minC = Integer.MAX_VALUE, maxR = -1, maxC = -1, cnt = 0;
        for (int i = 0; i < M; i++)
            for (int j = 0; j < N; j++)
                if (g[i][j] == ch) {
                    cnt++;
                    minR = Math.min(minR, i);
                    maxR = Math.max(maxR, i);
                    minC = Math.min(minC, j);
                    maxC = Math.max(maxC, j);
                }
        if (cnt == 0) return null;
        int o = (maxR == minR) ? 0 : 1;
        return new int[]{minR, minC, cnt, o};
    }
}