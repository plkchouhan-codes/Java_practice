package tcs2;

import java.io.*;
import java.util.*;

public class SolveTheExpression {

    static Map<String, Character> binToDigit = new HashMap<>();
    static Map<String, String> binToSymbol = new HashMap<>();

    static class Token {
        String type;  // "NUM", "OR", "AND", "NOT", "(", ")"
        String value; // Binary string for "NUM"

        Token(String type, String value) {
            this.type = type;
            this.value = value;
        }
    }

    static List<Token> tokens = new ArrayList<>();
    static int pos = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] lines = new String[9];

        for (int i = 0; i < 9; i++) {
            String line = br.readLine();
            lines[i] = (line == null) ? "" : line;
        }

        // 1. Parse digits 0-9 (first 3 lines, 10 characters * 3 width = 30)
        for (int i = 0; i < 3; i++) {
            lines[i] = padRight(lines[i], 30);
        }
        for (int d = 0; d < 10; d++) {
            String bin = getBinary(lines, 0, d * 3);
            binToDigit.put(bin, (char) ('0' + d));
        }

        // 2. Parse operators & brackets: OR, AND, NOT, (, ) (next 3 lines, 5 * 3 = 15)
        for (int i = 3; i < 6; i++) {
            lines[i] = padRight(lines[i], 15);
        }
        String[] ops = {"OR", "AND", "NOT", "(", ")"};
        for (int i = 0; i < 5; i++) {
            String bin = getBinary(lines, 3, i * 3);
            binToSymbol.put(bin, ops[i]);
        }

        // 3. Parse expression (last 3 lines)
        int maxLen = Math.max(lines[6].length(), Math.max(lines[7].length(), lines[8].length()));
        while (maxLen % 3 != 0) {
            maxLen++;
        }
        for (int i = 6; i < 9; i++) {
            lines[i] = padRight(lines[i], maxLen);
        }

        // Tokenize expression and merge consecutive digits into multi-digit binary strings
        for (int col = 0; col < maxLen; col += 3) {
            String bin = getBinary(lines, 6, col);
            if (binToDigit.containsKey(bin)) {
                if (!tokens.isEmpty() && tokens.get(tokens.size() - 1).type.equals("NUM")) {
                    tokens.get(tokens.size() - 1).value += bin;
                } else {
                    tokens.add(new Token("NUM", bin));
                }
            } else if (binToSymbol.containsKey(bin)) {
                String sym = binToSymbol.get(bin);
                tokens.add(new Token(sym, sym));
            }
        }

        // 4. Evaluate expression according to precedence
        String resultBin = parseAnd();

        // 5. Convert resulting binary string back to decimal number
        while (resultBin.length() % 9 != 0) {
            resultBin = "0" + resultBin;
        }

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < resultBin.length(); i += 9) {
            String chunk = resultBin.substring(i, i + 9);
            if (binToDigit.containsKey(chunk)) {
                ans.append(binToDigit.get(chunk));
            } else if (chunk.equals("000000000") && ans.length() > 0) {
                ans.append('0');
            }
        }

        String finalOutput = ans.toString().replaceFirst("^0+(?!$)", "");
        if (finalOutput.isEmpty()) finalOutput = "0";

        // Use print instead of println to avoid Presentation Error
        System.out.print(finalOutput);
    }

    // Precedence Level 4 (Lowest): Logical AND
    static String parseAnd() {
        String left = parseOr();
        while (pos < tokens.size() && tokens.get(pos).type.equals("AND")) {
            pos++;
            String right = parseOr();
            left = bitwiseAnd(left, right);
        }
        return left;
    }

    // Precedence Level 3: Logical OR
    static String parseOr() {
        String left = parseNot();
        while (pos < tokens.size() && tokens.get(pos).type.equals("OR")) {
            pos++;
            String right = parseNot();
            left = bitwiseOr(left, right);
        }
        return left;
    }

    // Precedence Level 2: Logical NOT (Unary)
    static String parseNot() {
        if (pos < tokens.size() && tokens.get(pos).type.equals("NOT")) {
            pos++;
            return bitwiseNot(parseNot());
        }
        return parsePrimary();
    }

    // Precedence Level 1 (Highest): Brackets & Operands
    static String parsePrimary() {
        Token t = tokens.get(pos);
        if (t.type.equals("(")) {
            pos++; // consume '('
            String val = parseAnd();
            if (pos < tokens.size() && tokens.get(pos).type.equals(")")) {
                pos++; // consume ')'
            }
            return val;
        }
        pos++;
        return t.value;
    }

    static String bitwiseNot(String a) {
        StringBuilder sb = new StringBuilder();
        for (char c : a.toCharArray()) {
            sb.append(c == '0' ? '1' : '0');
        }
        return sb.toString();
    }

    static String bitwiseAnd(String a, String b) {
        int len = Math.max(a.length(), b.length());
        a = padLeftZero(a, len);
        b = padLeftZero(b, len);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append((a.charAt(i) == '1' && b.charAt(i) == '1') ? '1' : '0');
        }
        return sb.toString();
    }

    static String bitwiseOr(String a, String b) {
        int len = Math.max(a.length(), b.length());
        a = padLeftZero(a, len);
        b = padLeftZero(b, len);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append((a.charAt(i) == '1' || b.charAt(i) == '1') ? '1' : '0');
        }
        return sb.toString();
    }

    static String getBinary(String[] lines, int startRow, int startCol) {
        StringBuilder sb = new StringBuilder(9);
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                sb.append(lines[r].charAt(c) == ' ' ? '0' : '1');
            }
        }
        return sb.toString();
    }

    static String padRight(String s, int n) {
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < n) {
            sb.append(' ');
        }
        return sb.toString();
    }

    static String padLeftZero(String s, int n) {
        StringBuilder sb = new StringBuilder();
        while (sb.length() + s.length() < n) {
            sb.append('0');
        }
        sb.append(s);
        return sb.toString();
    }
}