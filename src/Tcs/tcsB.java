package Tcs;

import java.util.Scanner;

public class tcsB {

    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        Point[] pts = new Point[n];

        for (int i = 0; i < n; i++) {
            pts[i] = new Point(scanner.nextDouble(), scanner.nextDouble());
        }

        double maxVolume = 0.0;

        for (double h = 0.1; h <= 10.0; h += 0.1) {
            h = Math.round(h * 10.0) / 10.0;

            double area = getShrunkArea(pts, n, h);

            if (area < 0) {
                break;
            }

            double volume = area * h;
            maxVolume = Math.max(maxVolume, volume);
        }

        System.out.printf("%.2f%n", maxVolume);
        scanner.close();
    }

    private static double getShrunkArea(Point[] pts, int n, double h) {
        double area = 0.0;
        double perimeter = 0.0;

        for (int i = 0; i < n; i++) {
            Point p1 = pts[i];
            Point p2 = pts[(i + 1) % n];

            area += (p1.x * p2.y) - (p2.x * p1.y);

            perimeter += Math.abs(p2.x - p1.x)
                    + Math.abs(p2.y - p1.y);
        }

        area = Math.abs(area) / 2.0;

        for (int i = 0; i < n; i++) {
            Point p1 = pts[i];
            Point p2 = pts[(i + 1) % n];

            double len = Math.hypot(p2.x - p1.x, p2.y - p1.y);

            if (len - 2 * h < 0.1 && len - h < 0.1) {
                return -1;
            }
        }

        double shrunkArea = area - perimeter * h + 4 * h * h;

        if (shrunkArea <= 0) {
            return -1;
        }

        return shrunkArea;
    }
}
