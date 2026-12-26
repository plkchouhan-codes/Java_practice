package tcs2;

import java.io.*;
import java.util.*;
public class Zoobin {
    static final int M = 10000;
    static String key(int[] e) {
        return Arrays.toString(e);
    }
    static int[] norm(List<Integer> list) {
        int[] a = new int[list.size()];
        for (int i = 0; i < a.length; i++) a[i] = list.get(i);
        Arrays.sort(a);
        return a;
    }
    static int enc(int a, int b) {
        return Math.min(a, b) * M + Math.max(a, b);
    }
    static Map<Integer, List<Integer>> adj;
    static List<List<Integer>> cycles;
    static void dfs(int s, int cur, List<Integer> path, Set<Integer> on) {
        List<Integer> neighbors = adj.get(cur);
        if (neighbors == null) return;
        for (int n : neighbors) {
            if (n == s && path.size() >= 3) {
                cycles.add(new ArrayList<>(path));
            } else if (n > s && !on.contains(n)) {
                path.add(n);
                on.add(n);
                dfs(s, n, path, on);
                on.remove(n);
                path.remove(path.size() - 1);
            }
        }
    }

    static List<List<Integer>> findCycles(int[] edges) {
        adj = new TreeMap<>();
        for (int e : edges) {
            int a = e / M, b = e % M;
            adj.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            adj.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }
        cycles = new ArrayList<>();
        for (int s : adj.keySet()) {
            List<Integer> path = new ArrayList<>();
            path.add(s);
            Set<Integer> on = new HashSet<>();
            on.add(s);
            dfs(s, s, path, on);
        }
        return cycles;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;

        StringTokenizer st = new StringTokenizer(line);
        if (!st.hasMoreTokens()) return;
        int E = Integer.parseInt(st.nextToken());

        List<Integer> stList = new ArrayList<>();
        List<Integer> tgList = new ArrayList<>();

        for (int i = 0; i < E; i++) {
            while (!st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            stList.add(enc(u, v));
        }

        for (int i = 0; i < E; i++) {
            while (!st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            tgList.add(enc(u, v));
        }

        int[] start = norm(stList);
        int[] target = norm(tgList);
        String tk = key(target);

        if (key(start).equals(tk)) {
            System.out.print(0);
            return;
        }

        Set<String> seen = new HashSet<>();
        Queue<int[]> q = new LinkedList<>();
        Queue<Integer> dist = new LinkedList<>();
        seen.add(key(start));
        q.add(start);
        dist.add(0);

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int d = dist.poll();

            for (List<Integer> c : findCycles(cur)) {
                for (int dir : new int[]{1, -1}) {
                    Map<Integer, Integer> p = new HashMap<>();
                    int sz = c.size();
                    for (int i = 0; i < sz; i++) {
                        int from = c.get(i);
                        int to = c.get((i + dir + sz) % sz);
                        p.put(from, to);
                    }

                    List<Integer> ne = new ArrayList<>();
                    for (int e : cur) {
                        int a = e / M, b = e % M;
                        a = p.getOrDefault(a, a);
                        b = p.getOrDefault(b, b);
                        ne.add(enc(a, b));
                    }

                    int[] nx = norm(ne);
                    String k = key(nx);

                    if (k.equals(tk)) {
                        System.out.print(d + 1);
                        return;
                    }

                    if (seen.add(k)) {
                        q.add(nx);
                        dist.add(d + 1);
                    }
                }
            }
        }
    }
}