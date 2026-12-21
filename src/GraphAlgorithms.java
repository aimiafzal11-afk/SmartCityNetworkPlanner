import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphAlgorithms {
    private CityGraph graph;
    public GraphAlgorithms(CityGraph graph) { this.graph = graph; }

    public void BFS(int start) {
        if (!valid(start)) return;
        boolean[] visited = new boolean[graph.getLocationCount()];
        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(start); visited[start] = true;
        System.out.print("BFS: ");
        while (!queue.isEmpty()) {
            int current = queue.remove();
            System.out.print(graph.getLocationName(current) + " ");
            for (int next : graph.getNeighbors(current)) if (!visited[next]) { visited[next] = true; queue.add(next); }
        }
        System.out.println();
    }

    public void DFS(int start) {
        if (!valid(start)) return;
        boolean[] visited = new boolean[graph.getLocationCount()];
        System.out.print("DFS: ");
        dfsVisit(start, visited);
        System.out.println();
    }
    private void dfsVisit(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(graph.getLocationName(current) + " ");
        for (int next : graph.getNeighbors(current)) if (!visited[next]) dfsVisit(next, visited);
    }

    public void checkConnectivity() {
        int n = graph.getLocationCount();
        boolean[] visited = new boolean[n];
        int areas = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                areas++;
                System.out.print("Area " + areas + ": ");
                dfsArea(i, visited);
                System.out.println();
            }
        }
        if (areas == 1) System.out.println("The city is connected.");
        else System.out.println("The city has " + areas + " separate areas.");
    }
    private void dfsArea(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(graph.getLocationName(current) + " ");
        for (int next : graph.getNeighbors(current)) if (!visited[next]) dfsArea(next, visited);
    }

    public void fewestRoads(int start, int end) {
        int n = graph.getLocationCount();
        if (!valid(start) || !valid(end)) return;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = -1;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(start); visited[start] = true;
        while (!queue.isEmpty()) {
            int current = queue.remove();
            for (int next : graph.getNeighbors(current)) if (!visited[next]) {
                visited[next] = true; parent[next] = current; queue.add(next);
            }
        }
        if (!visited[end]) { System.out.println("No route exists."); return; }
        ArrayList<Integer> path = new ArrayList<Integer>();
        int current = end;
        while (current != -1) { path.add(current); current = parent[current]; }
        System.out.print("Fewest-road route: ");
        for (int i = path.size() - 1; i >= 0; i--) System.out.print(graph.getLocationName(path.get(i)) + (i > 0 ? " -> " : ""));
        System.out.println("\nNumber of roads: " + (path.size() - 1));
    }
    private boolean valid(int index) {
        if (index < 0 || index >= graph.getLocationCount()) { System.out.println("Invalid location index."); return false; }
        return true;
    }
}
