import java.util.ArrayList;

public class Dijkstra {
    private CityGraph graph;
    public Dijkstra(CityGraph graph) { this.graph = graph; }

    // Finds shortest distances from one starting location.
    private double[] shortestPaths(int start, int[] parent) {
        int n = graph.getLocationCount();
        double[] distance = new double[n];
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) { distance[i] = Double.POSITIVE_INFINITY; parent[i] = -1; }
        distance[start] = 0;
        for (int count = 0; count < n; count++) {
            int current = -1;
            double smallest = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) if (!visited[i] && distance[i] < smallest) { smallest = distance[i]; current = i; }
            if (current == -1) break;
            visited[current] = true;
            for (int next = 0; next < n; next++) {
                double road = graph.getDistance(current, next);
                if (!visited[next] && !Double.isInfinite(road) && distance[current] + road < distance[next]) {
                    distance[next] = distance[current] + road;
                    parent[next] = current;
                }
            }
        }
        return distance;
    }

    public double dispatchAmbulance(int emergency) {
        int n = graph.getLocationCount();
        if (emergency < 0 || emergency >= n) { System.out.println("Invalid emergency location."); return -1; }
        int hospital = -1;
        double bestDistance = Double.POSITIVE_INFINITY;
        int[] bestParent = new int[n];
        for (int i = 0; i < n; i++) if (graph.getLocationType(i).equalsIgnoreCase("H")) {
            int[] parent = new int[n];
            double[] distance = shortestPaths(i, parent);
            if (distance[emergency] < bestDistance) { bestDistance = distance[emergency]; hospital = i; bestParent = parent; }
        }
        if (hospital == -1 || Double.isInfinite(bestDistance)) { System.out.println("No hospital can reach this location."); return -1; }
        ArrayList<Integer> path = new ArrayList<Integer>();
        int current = emergency;
        while (current != -1) { path.add(current); current = bestParent[current]; }
        System.out.println("Nearest hospital: " + graph.getLocationName(hospital));
        System.out.print("Route: ");
        for (int i = path.size() - 1; i >= 0; i--) System.out.print(graph.getLocationName(path.get(i)) + (i > 0 ? " -> " : ""));
        System.out.printf("\nDistance: %.2f km%n", bestDistance);
        return bestDistance;
    }

    public void closeRoad(int a, int b, int emergency) {
        double oldDistance = dispatchAmbulance(emergency);
        if (oldDistance < 0) return;
        if (!graph.removeRoad(a, b)) return;
        System.out.println("After closing the road:");
        double newDistance = dispatchAmbulance(emergency);
        if (newDistance < 0) System.out.println("No route is available now.");
        else System.out.printf("Extra distance: %.2f km%n", newDistance - oldDistance);
    }
}
