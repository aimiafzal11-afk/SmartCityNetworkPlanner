import java.util.ArrayList;

public class FloydWarshall {
    private CityGraph graph;
    private double[][] distance;
    private int[][] next;
    private int n;
    public FloydWarshall(CityGraph graph) {
        this.graph = graph;
        n = graph.getLocationCount();
        distance = new double[n][n];
        next = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            distance[i][j] = graph.getDistance(i, j);
            next[i][j] = Double.isInfinite(distance[i][j]) ? -1 : j;
        }
        // Try every location as an intermediate point.
        for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            if (!Double.isInfinite(distance[i][k]) && !Double.isInfinite(distance[k][j]) && distance[i][k] + distance[k][j] < distance[i][j]) {
                distance[i][j] = distance[i][k] + distance[k][j];
                next[i][j] = next[i][k];
            }
        }
    }
    public void displayDistanceTable() {
        System.out.println("\nSHORTEST DISTANCE TABLE");
        System.out.printf("%-17s", "");
        for (int i = 0; i < n; i++) System.out.printf("%-12s", graph.getLocationName(i));
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-17s", graph.getLocationName(i));
            for (int j = 0; j < n; j++) {
                if (Double.isInfinite(distance[i][j])) System.out.printf("%-12s", "INF");
                else System.out.printf("%-12.1f", distance[i][j]);
            }
            System.out.println();
        }
    }
    public void showShortestPath(int start, int end) {
        if (start < 0 || end < 0 || start >= n || end >= n) { System.out.println("Invalid indexes."); return; }
        if (next[start][end] == -1) { System.out.println("No path exists."); return; }
        System.out.print("Shortest path: " + graph.getLocationName(start));
        int current = start;
        while (current != end) { current = next[current][end]; System.out.print(" -> " + graph.getLocationName(current)); }
        System.out.printf("\nDistance: %.2f km%n", distance[start][end]);
    }
    public void recommendFireStation() {
        int best = -1;
        double smallestFarDistance = Double.POSITIVE_INFINITY;
        for (int i = 0; i < n; i++) {
            double farthest = 0;
            boolean canReachAll = true;
            for (int j = 0; j < n; j++) {
                if (Double.isInfinite(distance[i][j])) canReachAll = false;
                else if (distance[i][j] > farthest) farthest = distance[i][j];
            }
            if (canReachAll && farthest < smallestFarDistance) { smallestFarDistance = farthest; best = i; }
        }
        if (best == -1) System.out.println("No single location can reach every area.");
        else System.out.printf("Recommended fire station: %s (farthest distance %.2f km)%n", graph.getLocationName(best), smallestFarDistance);
    }
}
