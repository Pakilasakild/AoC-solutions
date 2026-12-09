import java.util.*;

public class Graph {
    private Map<Integer, Set<Integer>> adjList = new HashMap<>();

    public Graph() {
    }

    public Graph(Map<Integer, Set<Integer>> adjList) {
        this.adjList = adjList;
    }

    public Map<Integer, Set<Integer>> getAdjList() {
        return adjList;
    }

    public void setAdjList(Map<Integer, Set<Integer>> adjList) {
        this.adjList = adjList;
    }

    public void addVertex(int v) {
        adjList.putIfAbsent(v, new HashSet<>());
    }

    public void addEdge(int u, int v) {
        adjList.putIfAbsent(u, new HashSet<>());
        adjList.putIfAbsent(v, new HashSet<>());

        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    public Set<Integer> getNeighbors(int v) {
        return adjList.getOrDefault(v, Set.of());
    }
    public List<Integer> getVerticesWithTwo() {
        List<Integer> verts = new ArrayList<>();
        adjList.forEach((key, value) ->
        {
            if (value.size() == 2)
            {
                verts.add(key);
            }
        });
        return verts;
    }
}