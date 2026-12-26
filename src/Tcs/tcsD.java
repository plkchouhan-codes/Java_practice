//package Tcs;
//
//import java.util.*;
//
//public class tcsD {
//
//    static class Slide {
//        int x1, y1, x2, y2;
//
//        Slide(int a, int b, int c, int d) {
//            x1 = a;
//            y1 = b;
//            x2 = c;
//            y2 = d;
//        }
//
//        boolean contains(int x, int y) {
//            return Math.abs(x - x1) == Math.abs(y - y1)
//                    && Math.abs(x - x2) == Math.abs(y - y2)
//                    && x >= Math.min(x1, x2)
//                    && x <= Math.max(x1, x2);
//        }
//
//        int lowerY() {
//            return Math.min(y1, y2);
//        }
//
//        int[] nextDown(int x, int y) {
//            if (!contains(x, y) || y == lowerY()) {
//                return null;
//            }
//
//            if (y1 < y2) {
//                return new int[]{x - 1, y - 1};
//            }
//
//            return new int[]{x + 1, y - 1};
//        }
//    }
//
//    static List<Slide> slides = new ArrayList<>();
//
//    static int[] fall(int x, int y) {
//        int bestY = 0;
//
//        for (Slide s : slides) {
//            if (x < Math.min(s.x1, s.x2)
//                    || x > Math.max(s.x1, s.x2)) {
//                continue;
//            }
//
//            int sy = s.y1 + (x - s.x1)
//                    * (s.y2 - s.y1)
//                    / (s.x2 - s.x1);
//
//            if (sy < y && sy > bestY) {
//                bestY = sy;
//            }
//        }
//
//        return new int[]{x, bestY};
//    }
//
//    static List<Slide> atPoint(int x, int y) {
//        List<Slide> result = new ArrayList<>();
//
//        for (Slide s : slides) {
//            if (s.contains(x, y)) {
//                result.add(s);
//            }
//        }
//
//        return result;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//
//        for (int i = 0; i < n; i++) {
//            slides.add(new Slide(
//                    sc.nextInt(),
//                    sc.nextInt(),
//                    sc.nextInt(),
//                    sc.nextInt()
//            ));
//        }
//
//        int x = sc.nextInt();
//        int y = sc.nextInt();
//        int energy = sc.nextInt();
//
//        while (y > 0) {
//            int[] landing = fall(x, y);
//            x = landing[0];
//            y = landing[1];
//
//            if (y == 0) {
//                break;
//            }
//
//            List<Slide> touching = atPoint(x, y);
//
//            if (touching.isEmpty()) {
//                break;
//            }
//
//            Slide current = null;
//
//            for (Slide s : touching) {
//                if (s.nextDown(x, y) != null) {
//                    current = s;
//                    break;
//                }
//            }
//
//            if (current == null) {
//                break;
//            }
//
//            while (true) {
//                touching = atPoint(x, y);
//
//                if (touching.size() > 1) {
//                    int cost = x * y;
//
//                    if (energy < cost) {
//                        System.out.println(x + " " + y);
//                        return;
//                    }
//
//                    energy -= cost;
//                }
//
//                int[] next = current.nextDown(x, y);
//
//                if (next == null) {
//                    break;
//                }
//
//                if (energy == 0) {
//                    System.out.println(x + " " + y);
//                    return;
//                }
//
//                x = next[0];
//                y = next[1];
//                energy--;
//
//                if (y == 0) {
//                    break;
//                }
//
//                if (y == current.lowerY()) {
//                    break;
//                }
//            }
//        }
//
//        System.out.println(x + " " + y);
//        sc.close();
//    }
//}
//
