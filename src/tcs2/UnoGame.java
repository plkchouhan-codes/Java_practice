package tcs2;

import java.util.*;

public class UnoGame {
    static class Item implements Comparable<Item> {
        List<String> members;
        int totalSkill;
        int count;
        double density;

        Item(List<String> members, int totalSkill) {
            this.members = members;
            this.totalSkill = totalSkill;
            this.count = members.size();
            this.density = (double) count / totalSkill;
        }

        @Override
        public int compareTo(Item other) {
            return Double.compare(other.density, this.density);
        }
    }

    static class Rival {
        String u, v;
        Rival(String u, String v) {
            this.u = u;
            this.v = v;
        }
    }

    static int maxPlayers = 0;
    static List<Item> items = new ArrayList<>();
    static Map<String, String> friendMap = new HashMap<>();
    static List<Rival> rivals = new ArrayList<>();
    static Map<String, Integer> playerIndex = new HashMap<>();
    static int maxLimit = 0;
    static int[] suffixMaxPlayers;

    public static void main(String[] args) {
        maxPlayers = 0;
        items.clear();
        friendMap.clear();
        rivals.clear();
        playerIndex.clear();
        maxLimit = 0;

        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        String[] names = new String[n];
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
        }

        int[] skills = new int[n];
        for (int i = 0; i < n; i++) {
            skills[i] = sc.nextInt();
            playerIndex.put(names[i], skills[i]);
        }

        int n1 = sc.nextInt();
        Set<String> processed = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            String u = sc.next();
            String v = sc.next();
            friendMap.put(u, v);
            friendMap.put(v, u);
        }

        int n2 = sc.nextInt();
        for (int i = 0; i < n2; i++) {
            String u = sc.next();
            String v = sc.next();
            rivals.add(new Rival(u, v));
        }

        maxLimit = sc.nextInt();

        for (String name : names) {
            if (processed.contains(name)) continue;

            if (friendMap.containsKey(name)) {
                String friend = friendMap.get(name);
                processed.add(name);
                processed.add(friend);

                List<String> pair = new ArrayList<>();
                pair.add(name);
                pair.add(friend);
                int combinedSkill = playerIndex.get(name) + playerIndex.get(friend);
                items.add(new Item(pair, combinedSkill));
            } else {
                processed.add(name);
                List<String> single = new ArrayList<>();
                single.add(name);
                items.add(new Item(single, playerIndex.get(name)));
            }
        }

        Collections.sort(items);

        int sz = items.size();
        suffixMaxPlayers = new int[sz + 1];
        for (int i = sz - 1; i >= 0; i--) {
            suffixMaxPlayers[i] = suffixMaxPlayers[i + 1] + items.get(i).count;
        }

        backtrack(0, 0, 0, new HashSet<>());

        // Exactly print the integer with a standard newline
        System.out.print(maxPlayers);
        sc.close();
    }

    private static void backtrack(int index, int currentSkill, int currentPlayerCount, Set<String> currentSelected) {
        if (currentPlayerCount > maxPlayers) {
            maxPlayers = currentPlayerCount;
        }

        if (index == items.size()) {
            return;
        }

        if (currentPlayerCount + suffixMaxPlayers[index] <= maxPlayers) {
            return;
        }

        Item item = items.get(index);
        if (currentSkill + item.totalSkill <= maxLimit) {
            boolean valid = true;
            for (String member : item.members) {
                for (Rival rival : rivals) {
                    if ((rival.u.equals(member) && currentSelected.contains(rival.v)) ||
                            (rival.v.equals(member) && currentSelected.contains(rival.u))) {
                        valid = false;
                        break;
                    }
                }
                if (!valid) break;
            }

            if (valid) {
                Set<String> nextSelected = new HashSet<>(currentSelected);
                nextSelected.addAll(item.members);
                backtrack(index + 1, currentSkill + item.totalSkill, currentPlayerCount + item.count, nextSelected);
            }
        }

        backtrack(index + 1, currentSkill, currentPlayerCount, currentSelected);
    }
}