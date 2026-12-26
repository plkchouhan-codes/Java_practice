package Tcs;

import java.util.*;

public class tcsE {

    static class Segment {
        int x1, y1, x2, y2;

        Segment(int a, int b, int c, int d) {
            x1 = Math.min(a, c);
            y1 = Math.min(b, d);
            x2 = Math.max(a, c);
            y2 = Math.max(b, d);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<Segment> segments = new ArrayList<>();
        TreeSet<Integer> xSet = new TreeSet<>();
        TreeSet<Integer> ySet = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            Segment s = new Segment(
                    sc.nextInt(), sc.nextInt(),
                    sc.nextInt(), sc.nextInt()
            );

            segments.add(s);
            xSet.add(s.x1);
            xSet.add(s.x2);
            ySet.add(s.y1);
            ySet.add(s.y2);
        }

        List<Integer> xs = new ArrayList<>(xSet);
        List<Integer> ys = new ArrayList<>(ySet);

        int X = xs.size();
        int Y = ys.size();

        Map<Integer, Integer> xi = new HashMap<>();
        Map<Integer, Integer> yi = new HashMap<>();

        for (int i = 0; i < X; i++) {
            xi.put(xs.get(i), i);
        }

        for (int i = 0; i < Y; i++) {
            yi.put(ys.get(i), i);
        }

        boolean[][] h = new boolean[Y][X - 1];
        boolean[][] v = new boolean[X][Y - 1];

        for (Segment s : segments) {
            if (s.y1 == s.y2) {
                int row = yi.get(s.y1);
                int left = xi.get(s.x1);
                int right = xi.get(s.x2);

                for (int k = left; k < right; k++) {
                    h[row][k] = true;
                }
            } else if (s.x1 == s.x2) {
                int col = xi.get(s.x1);
                int bottom = yi.get(s.y1);
                int top = yi.get(s.y2);

                for (int k = bottom; k < top; k++) {
                    v[col][k] = true;
                }
            }
        }

        int[][] hp = new int[Y][X];
        int[][] vp = new int[X][Y];

        for (int i = 0; i < Y; i++) {
            for (int j = 0; j < X - 1; j++) {
                hp[i][j + 1] = hp[i][j] + (h[i][j] ? 0 : 1);
            }
        }

        for (int i = 0; i < X; i++) {
            for (int j = 0; j < Y - 1; j++) {
                vp[i][j + 1] = vp[i][j] + (v[i][j] ? 0 : 1);
            }
        }

        long count = 0;

        for (int left = 0; left < X; left++) {
            for (int right = left + 1; right < X; right++) {
                for (int bottom = 0; bottom < Y; bottom++) {
                    for (int top = bottom + 1; top < Y; top++) {

                        boolean bottomSide =
                                hp[bottom][right] - hp[bottom][left] == 0;

                        boolean topSide =
                                hp[top][right] - hp[top][left] == 0;

                        boolean leftSide =
                                vp[left][top] - vp[left][bottom] == 0;

                        boolean rightSide =
                                vp[right][top] - vp[right][bottom] == 0;

                        if (bottomSide && topSide
                                && leftSide && rightSide) {
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println(count);
        sc.close();
    }
}
