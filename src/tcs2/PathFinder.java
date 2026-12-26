package tcs2;

import java.util.*;

public class PathFinder {

    static class Node implements Comparable<Node> {
        int r, c, cost;

        Node(int r, int c, int cost) {
            this.r = r;
            this.c = c;
            this.cost = cost;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int N = sc.nextInt();
        int M = sc.nextInt();

        int[][] grid = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int startR = sc.nextInt() - 1;
        int startC = sc.nextInt() - 1;
        int destR = sc.nextInt() - 1;
        int destC = sc.nextInt() - 1;

        int K = sc.nextInt();
        boolean[][] blocked = new boolean[N][M];
        for (int i = 0; i < K; i++) {
            int br = sc.nextInt() - 1;
            int bc = sc.nextInt() - 1;
            if (br >= 0 && br < N && bc >= 0 && bc < M) {
                blocked[br][bc] = true;
            }
        }

        int[][] dist = new int[N][M];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[startR][startC] = 0;
        pq.offer(new Node(startR, startC, 0));

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int r = curr.r;
            int c = curr.c;
            int d = curr.cost;

            if (d > dist[r][c]) continue;
            if (r == destR && c == destC) {
                // println की जगह print का उपयोग किया गया है
                System.out.print(d);
                return;
            }

            List<int[]> neighbors = new ArrayList<>();
            for (int dir = 0; dir < 8; dir++) {
                int nr = r + DR[dir];
                int nc = c + DC[dir];
                if (nr >= 0 && nr < N && nc >= 0 && nc < M && !blocked[nr][nc]) {
                    neighbors.add(new int[]{nr, nc});
                }
            }

            for (int[] next : neighbors) {
                int nr = next[0];
                int nc = next[1];

                int maxComp = grid[r][c];

                for (int[] other : neighbors) {
                    if (other[0] == nr && other[1] == nc) continue;
                    maxComp = Math.max(maxComp, grid[other[0]][other[1]]);
                }

                int addCost = Math.max(0, (maxComp + 1) - grid[nr][nc]);

                if (dist[r][c] + addCost < dist[nr][nc]) {
                    dist[nr][nc] = dist[r][c] + addCost;
                    pq.offer(new Node(nr, nc, dist[nr][nc]));
                }
            }
        }

        System.out.print(-1);
    }
}