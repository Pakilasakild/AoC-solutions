import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class RC {
    public static List<int[]> read(String fileName) throws IOException {
        List<int[]> connections = new ArrayList<>();

        for (String line : Files.readAllLines(Paths.get(fileName))) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("-");
            String[] targets = parts[1].split(",");

            int[] arr = new int[targets.length + 1];
            arr[0] = Integer.parseInt(parts[0].trim());

            for (int i = 0; i < targets.length; i++) {
                arr[i + 1] = Integer.parseInt(targets[i].trim());
            }

            connections.add(arr);
        }

        return connections;
    }
}
