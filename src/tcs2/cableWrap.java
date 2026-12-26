package tcs2;

import java.util.*;
import java.io.*;

public class cableWrap {
    static int N, M;
    static char[][] g;
    static boolean horizontal;
    static boolean[][] node, cross;

    static boolean isC(int r, int c) {
        return r >= 0 && c >= 0 && r < N && c < M && g[r][c] == 'C';
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder all = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) all.append(line.replace("\r", "")).append(' ');
        StringTokenizer st = new StringTokenizer(all.toString());
        if (!st.hasMoreTokens()) return;
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();
        while (st.hasMoreTokens()) sb.append(st.nextToken());
        g = new char[N][M];
        int idx = 0;
        for (int i = 0; i < N; i++)
            for (int j = 0; j < M; j++) g[i][j] = sb.charAt(idx++);

        int rr = -1, rc = -1;
        boolean sameRow = true, sameCol = true;
        int cnt = 0;
        for (int i = 0; i < N; i++)
            for (int j = 0; j < M; j++)
                if (g[i][j] == 'R') {
                    if (cnt == 0) { rr = i; rc = j; }
                    else {
                        if (i != rr) sameRow = false;
                        if (j != rc) sameCol = false;
                    }
                    cnt++;
                }
        if (cnt == 0) {
            System.out.print(0);
            return;
        }
        horizontal = sameRow; // rod lies along a row

        node = new boolean[N][M];
        cross = new boolean[N][M];
        for (int i = 0; i < N; i++)
            for (int j = 0; j < M; j++) {
                boolean onLine = horizontal ? i == rr : j == rc;
                if (g[i][j] == 'C') {
                    node[i][j] = true;
                    if (onLine) cross[i][j] = true;
                } else if (g[i][j] == 'R' && onLine) {
                    boolean perp = horizontal
                            ? (isC(i - 1, j) && isC(i + 1, j))
                            : (isC(i, j - 1) && isC(i, j + 1));
                    if (perp) { node[i][j] = true; cross[i][j] = true; }
                }
            }

        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};

        int sr = -1, sc = -1;
        outer:
        for (int i = 0; i < N; i++)
            for (int j = 0; j < M; j++)
                if (node[i][j] && nbrs(i, j, dr, dc).size() <= 1) { sr = i; sc = j; break outer; }
        if (sr == -1) {
            System.out.print(0);
            return;
        }

        boolean[][] vis = new boolean[N][M];
        int r = sr, c = sc, pr = -1, pc = -1;
        int sum = 0;
        while (true) {
            vis[r][c] = true;
            if (cross[r][c] && pr != -1) {
                int d = horizontal ? (r - pr) : (c - pc); // +1 forward, -1 backward
                boolean over = g[r][c] == 'C';
                sum += (over ? 1 : -1) * d;
            }
            int nr = -1, nc = -1;
            for (int[] nb : nbrs(r, c, dr, dc))
                if (!vis[nb[0]][nb[1]]) { nr = nb[0]; nc = nb[1]; break; }
            if (nr == -1) break;
            pr = r; pc = c;
            r = nr; c = nc;
        }
        // Clean printing without extra lines or spaces
        System.out.print(Math.abs(sum) / 2);
    }

    static List<int[]> nbrs(int r, int c, int[] dr, int[] dc) {
        List<int[]> res = new ArrayList<>();
        for (int k = 0; k < 4; k++) {
            boolean vert = dr[k] != 0;
            if (cross[r][c] && horizontal != vert) continue;
            int nr = r + dr[k], nc = c + dc[k];
            if (nr < 0 || nc < 0 || nr >= N || nc >= M || !node[nr][nc]) continue;
            if (cross[nr][nc] && horizontal != vert) continue;
            res.add(new int[]{nr, nc});
        }
        return res;
    }
}