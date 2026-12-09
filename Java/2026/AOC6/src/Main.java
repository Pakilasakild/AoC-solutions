import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

void main() throws IOException {
    List<int[]> connections = RC.read("input.txt");
    Graph graph = new Graph();
    for (int[] c : connections) {
        for (int j = 1; j < c.length; j++) {
            graph.addEdge(c[0], c[j]);
        }
    }
    System.out.println(Helpers.findCenterLight(graph)); //P1

    List<Integer> verts = graph.getVerticesWithTwo();
    Map<Integer, Integer[]> coordinates = new HashMap<>();
    coordinates.put(verts.getFirst(), new Integer[]{0, 0});
    Helpers.assignCornerCoordinates(verts, coordinates, graph);
    Helpers.getLogicalCoordinates(coordinates, graph);
    int[] c = Helpers.findTZTS(coordinates, graph);
    System.out.println(c[0] + "," + c[1]);
}

