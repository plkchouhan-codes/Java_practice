//package Tcs;
//
//import java.util.*;
//
//public class tcsC {
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int[][] rect = new int[n][4];
//
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < 4; j++) {
//                rect[i][j] = sc.nextInt();
//            }
//        }
//
//        int px1 = sc.nextInt();
//        int py1 = sc.nextInt();
//        int px2 = sc.nextInt();
//        int py2 = sc.nextInt();
//
//        TreeSet<Integer> xCuts = new TreeSet<>();
//        TreeSet<Integer> yCuts = new TreeSet<>();
//
//        xCuts.add(px1);
//        xCuts.add(px2);
//        yCuts.add(py1);
//        yCuts.add(py2);
//
//        for (int x = px1 + 1; x < px2; x++) {
//            boolean valid = true;
//
//            for (int i = 0; i < n; i++) {
//                if (rect[i][0] < x && x < rect[i][2]) {
//                    valid = false;
//                    break;
//                }
//            }
//
//            if (valid) {
//                xCuts.add(x);
//            }
//        }
//
//        for (int y = py1 + 1; y < py2; y++) {
//            boolean valid = true;
//
//            for (int i = 0; i < n; i++) {
//                if (rect[i][1] < y && y < rect[i][3]) {
//                    valid = false;
//                    break;
//                }
//            }
//
//            if (valid) {
//                yCuts.add(y);
//            }
//        }
//
//        int minWidth = Integer.MAX_VALUE;
//        Integer prev = null;
//
//        for (int x : xCuts) {
//            if (prev != null) {
//                minWidth = Math.min(minWidth, x - prev);
//            }
//            prev = x;
//        }
//
//        int minHeight = Integer.MAX_VALUE;
//        prev = null;
//
//        for (int y : yCuts) {
//            if (prev != null) {
//                minHeight = Math.min(minHeight, y - prev);
//            }
//            prev = y;
//        }
//
//        System.out.println((long) minWidth * minHeight);
//
//        sc.close();
//    }
//}
