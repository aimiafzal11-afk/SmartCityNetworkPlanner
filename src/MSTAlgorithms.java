import java.util.ArrayList;

public class MSTAlgorithms {
    private CityGraph graph;
    public MSTAlgorithms(CityGraph graph) { this.graph = graph; }

    public void kruskal() {
        int n = graph.getLocationCount();
        ArrayList<Integer> from = new ArrayList<Integer>();
        ArrayList<Integer> to = new ArrayList<Integer>();
        ArrayList<Double> cost = new ArrayList<Double>();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) {
            if (!Double.isInfinite(graph.getDistance(i, j))) {
                from.add(i); to.add(j); cost.add(graph.getDistance(i, j));
            }
        }
        // Sort roads from smallest to largest using a simple bubble sort.
        for (int i = 0; i < cost.size(); i++) for (int j = 0; j < cost.size() - 1; j++) {
            if (cost.get(j) > cost.get(j + 1)) {
                double c = cost.get(j); cost.set(j, cost.get(j + 1)); cost.set(j + 1, c);
                int a = from.get(j); from.set(j, from.get(j + 1)); from.set(j + 1, a);
                int b = to.get(j); to.set(j, to.get(j + 1)); to.set(j + 1, b);
            }
        }
        DisjointSet ds = new DisjointSet(n);
        double total = 0;
        int accepted = 0;
        System.out.println("\nKRUSKAL");
        for (int i = 0; i < cost.size(); i++) {
            int a = from.get(i), b = to.get(i);
            if (ds.union(a, b)) {
                total += cost.get(i); accepted++;
                System.out.println("ACCEPTED: " + graph.getLocationName(a) + " - " + graph.getLocationName(b) + " : " + cost.get(i) + " km");
            } else {
                System.out.println("REJECTED: " + graph.getLocationName(a) + " - " + graph.getLocationName(b) + " : cycle would form");
            }
        }
        System.out.printf("Total cable: %.2f km%n", total);
        if (accepted != n - 1) System.out.println("Graph is disconnected; a complete network is not possible.");
    }

    public void prim(int start) {
        int n = graph.getLocationCount();
        if (start < 0 || start >= n) { System.out.println("Invalid start."); return; }
        boolean[] visited = new boolean[n];
        MinHeap heap = new MinHeap(n * n + 5);
        visited[start] = true;
        for (int j = 0; j < n; j++) if (!Double.isInfinite(graph.getDistance(start, j)) && j != start)
            heap.insert(j, graph.getDistance(start, j), start);
        double total = 0;
        int accepted = 0;
        System.out.println("\nPRIM");
        while (!heap.isEmpty() && accepted < n - 1) {
            double w = heap.getMinWeight();
            int parent = heap.getMinParent();
            int v = heap.removeMin();
            if (visited[v]) continue;
            visited[v] = true; total += w; accepted++;
            System.out.println("SELECTED: " + graph.getLocationName(parent) + " - " + graph.getLocationName(v) + " : " + w + " km");
            for (int j = 0; j < n; j++) if (!visited[j] && !Double.isInfinite(graph.getDistance(v, j)))
                heap.insert(j, graph.getDistance(v, j), v);
        }
        System.out.printf("Total cable: %.2f km%n", total);
        if (accepted != n - 1) System.out.println("Graph is disconnected; a complete network is not possible.");
    }
}
