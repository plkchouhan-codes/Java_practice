//package Tcs;
//
//import java.util.*;
//
//public class tcsA {
//
//    static char[][] rotateRight(char[][] box) {
//        int m = box.length;
//        int n = box[0].length;
//
//        char[][] rotated = new char[n][m];
//
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                rotated[j][m - 1 - i] = box[i][j];
//            }
//        }
//
//        return rotated;
//    }
//
//    static char[][] rotateLeft(char[][] box) {
//        int m = box.length;
//        int n = box[0].length;
//
//        char[][] rotated = new char[n][m];
//
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                rotated[n - 1 - j][i] = box[i][j];
//            }
//        }
//
//        return rotated;
//    }
//
//    static void applyGravity(char[][] box) {
//        int m = box.length;
//        int n = box[0].length;
//
//        for (int j = 0; j < n; j++) {
//            int write = m - 1;
//
//            for (int i = m - 1; i >= 0; i--) {
//                if (box[i][j] == '*') {
//                    box[i][j] = '.';
//                    box[write][j] = '*';
//                    write--;
//                }
//            }
//
//            for (int i = write; i >= 0; i--) {
//                box[i][j] = '.';
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int m = sc.nextInt();
//        int n = sc.nextInt();
//
//        char[][] box = new char[m][n];
//
//        for (int i = 0; i < m; i++) {
//            for (int j = 0; j < n; j++) {
//                box[i][j] = sc.next().charAt(0);
//            }
//        }
//
//        // Apply gravity initially
//        applyGravity(box);
//
//        int k = sc.nextInt();
//
//        for (int i = 0; i < k; i++) {
//            String direction = sc.next().toLowerCase();
//
//            if (direction.equals("right")) {
//                box = rotateRight(box);
//            } else if (direction.equals("left")) {
//                box = rotateLeft(box);
//            }
//
//            // Apply gravity after rotation
//            applyGravity(box);
//        }
//
//        // Print final box
//        for (int i = 0; i < box.length; i++) {
//            for (int j = 0; j < box[0].length; j++) {
//                if (j > 0) {
//                    System.out.print(" ");
//                }
//
//                System.out.print(box[i][j]);
//            }
//            System.out.println();
//        }
//
//        sc.close();
//    }
//}