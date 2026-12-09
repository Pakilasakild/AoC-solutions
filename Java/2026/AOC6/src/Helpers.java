import java.util.*;

public class Helpers {
    public static int findCenterLight(Graph graph) {
        int bestLight = -1;
        int smallestMaxDist = Integer.MAX_VALUE;

        for (int start : graph.getAdjList().keySet()) {
            int maxDist = getMaxDistance(start, graph);
            if (maxDist < smallestMaxDist) {
                smallestMaxDist = maxDist;
                bestLight = start;
            }
        }

        return bestLight;
    }

    public static int getMaxDistance(int start, Graph graph) {
        Map<Integer, Integer> distance = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();

        distance.put(start, 0);
        queue.add(start);
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            int nextDist = distance.get(current) + 1;

            for (int neighbor : graph.getNeighbors(current)) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, nextDist);
                    maxDist = nextDist;
                    queue.add(neighbor);
                }
            }
        }

        return maxDist;
    }

    public static int[] findTZTS(Map<Integer, Integer[]> coordinates, Graph graph) {
        double dx2 = -18, dy2 = 29;
        double dx3 = 9, dy3 = 5;

        Integer[] c1 = coordinates.get(1);
        Integer[] c2 = coordinates.get(2);
        Integer[] c3 = coordinates.get(3);
        Integer[] c2026 = coordinates.get(2026);

        // Logical offsets from light 1
        double dr2 = c2[0] - c1[0];
        double dc2 = c2[1] - c1[1];
        double dr3 = c3[0] - c1[0];
        double dc3 = c3[1] - c1[1];

        // Real (x, y) change per 1 logical row step and per 1 logical column step
        double D = dr2 * dc3 - dc2 * dr3;
        double dxr = (dx2 * dc3 - dc2 * dx3) / D;
        double dxc = (dr2 * dx3 - dx2 * dr3) / D;
        double dyr = (dy2 * dc3 - dc2 * dy3) / D;
        double dyc = (dr2 * dy3 - dy2 * dr3) / D;

        // Logical offset of light 2026 from light 1
        double dr2026 = c2026[0] - c1[0];
        double dc2026 = c2026[1] - c1[1];

        int[] xy = new int[2];
        xy[0] = (int) Math.round(47 + dr2026 * dxr + dc2026 * dxc);
        xy[1] = (int) Math.round(30 + dr2026 * dyr + dc2026 * dyc);
        return xy;
    }

    public static void assignCornerCoordinates(List<Integer> verts, Map<Integer, Integer[]> coordinates, Graph graph) {
        int topLeft = verts.getFirst();
        Map<Integer, Integer> dist = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        dist.put(topLeft, 0);
        queue.add(topLeft);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            int nextDist = dist.get(curr) + 1;

            for (int neighbor : graph.getNeighbors(curr)) {
                if (!dist.containsKey(neighbor)) {
                    dist.put(neighbor, nextDist);
                    queue.add(neighbor);
                }
            }
        }
        int n = (int) Math.round(Math.sqrt(dist.size()));
        boolean assignedTopRight = false;

        for (int corner : verts) {
            if (corner == topLeft) {
                continue;
            }

            int d = dist.get(corner);
            if (d == 2 * (n - 1)) {
                coordinates.put(corner, new Integer[]{n - 1, n - 1});
            } else if (d == n - 1) {
                if (!assignedTopRight) {
                    coordinates.put(corner, new Integer[]{0, n - 1});
                    assignedTopRight = true;
                } else {
                    coordinates.put(corner, new Integer[]{n - 1, 0});
                }
            }
        }
    }
    private static Map<Integer, Integer> getDistances(int start, Graph graph) {
        Map<Integer, Integer> dist = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int next : graph.getNeighbors(curr)) {
                if (!dist.containsKey(next)) {
                    dist.put(next, dist.get(curr) + 1);
                    queue.add(next);
                }
            }
        }
        return dist;
    }

    public static void getLogicalCoordinates(Map<Integer, Integer[]> coordinates, Graph graph) {
        int n = (int) Math.round(Math.sqrt(graph.getAdjList().size()));

        int topLeft = -1;
        int topRight = -1;

        // Find the (0, 0) and (0, n - 1) corners already assigned in coordinates
        for (Map.Entry<Integer, Integer[]> entry : coordinates.entrySet()) {
            Integer[] pos = entry.getValue();
            if (pos[0] == 0 && pos[1] == 0) {
                topLeft = entry.getKey();
            } else if (pos[0] == 0 && pos[1] == n - 1) {
                topRight = entry.getKey();
            }
        }

        Map<Integer, Integer> d1 = getDistances(topLeft, graph);
        Map<Integer, Integer> d2 = getDistances(topRight, graph);

        for (int v : graph.getAdjList().keySet()) {
            int r = (d1.get(v) + d2.get(v) - (n - 1)) / 2;
            int c = d1.get(v) - r;
            coordinates.put(v, new Integer[]{r, c});
        }
    }
}
