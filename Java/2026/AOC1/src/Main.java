import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Long, Integer> counts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLong()) {
            long id = sc.nextLong();
            if (id == -1) break;
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }
        sc.close();

        var list = new ArrayList<>(counts.entrySet());
        list.sort(Map.Entry.comparingByValue());

        int n = list.size();
        long part1 = 1, part2 = 1;
        for (int i = 0; i < 3; i++) {
            part2 *= list.get(i).getKey();         // 3 least common (first 3)
            part1 *= list.get(n - 1 - i).getKey(); // 3 most common (last 3)
        }

        System.out.println("Part 1: " + part1);
        System.out.println("Part 2: " + part2);
    }
}