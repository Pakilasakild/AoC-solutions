import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

void main() {
    List<Button> buttons = readButtons();

    // Part 1: At most 3 presses, no 4-digit display limit
    Map<Long, String> part1Paths = findReachablePaths(buttons, 3, false);
    long part1Sum = sumKeys(part1Paths);

    // Part 2: Unlimited presses, screen capped at 4 digits (9999)
    Map<Long, String> part2Paths = findReachablePaths(buttons, Integer.MAX_VALUE, true);
    long part2Sum = sumKeys(part2Paths);

    writeOutput(part1Paths, part2Paths);

    IO.println("Part 1: " + part1Sum);
    IO.println("Part 2: " + part2Sum);
}

List<Button> readButtons() {
    try {
        String content = Files.readString(Path.of("input.txt")).trim();
        if (content.isEmpty()) return List.of();

        String[] rawTokens = content.split("\\s+");
        List<Button> buttons = new ArrayList<>(rawTokens.length);
        for (String token : rawTokens) {
            String stripped = token.substring(1, token.length() - 1);
            buttons.add(Button.parse(stripped));
        }
        return buttons;
    } catch (IOException e) {
        throw new RuntimeException("Could not read file: " + "input.txt", e);
    }
}

Map<Long, String> findReachablePaths(List<Button> buttons, int maxPresses, boolean capAtFourDigits) {
    Map<Long, String> paths = new TreeMap<>();
    Set<Long> currentLayer = new HashSet<>();

    paths.put(0L, "(no buttons pushed)");
    currentLayer.add(0L);

    int press = 0;
    while (!currentLayer.isEmpty() && press < maxPresses) {
        press++;
        Set<Long> nextLayer = new HashSet<>();

        for (long current : currentLayer) {
            for (Button btn : buttons) {
                long next = btn.apply(current, capAtFourDigits);
                if (!paths.containsKey(next)) {
                    String prefix = (current == 0L) ? "" : paths.get(current);
                    paths.put(next, prefix + btn.format());
                    nextLayer.add(next);
                }
            }
        }

        currentLayer = nextLayer;
    }

    return paths;
}

long sumKeys(Map<Long, String> paths) {
    return paths.keySet().stream().mapToLong(Long::longValue).sum();
}

void writeOutput(Map<Long, String> part1Paths, Map<Long, String> part2Paths) {
    List<String> lines = new ArrayList<>(part1Paths.size() + part2Paths.size() + 8);

    lines.add("=== PART 1 (Max 3 presses, uncapped) ===");
    part1Paths.forEach((value, path) -> lines.add(value + ": " + path));
    lines.add("Distinct values (Part 1): " + part1Paths.size());
    lines.add("");

    lines.add("=== PART 2 (Unlimited presses, 4-digit cap) ===");
    part2Paths.forEach((value, path) -> lines.add(value + ": " + path));
    lines.add("Distinct values (Part 2): " + part2Paths.size());

    try {
        Files.write(Path.of("output.txt"), lines);
    } catch (IOException e) {
        throw new RuntimeException("Could not write file: " + "output.txt", e);
    }
}