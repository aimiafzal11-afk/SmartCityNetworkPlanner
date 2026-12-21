import java.util.ArrayList;

// Undirected weighted graph stored in adjacency list and matrix.
public class CityGraph {
    private ArrayList<Location> locations = new ArrayList<Location>();
    private ArrayList<ArrayList<Integer>> neighbors = new ArrayList<ArrayList<Integer>>();
    private double[][] matrix;
    private int capacity;

    public CityGraph(int capacity) {
        this.capacity = capacity;
        matrix = new double[capacity][capacity];
        resetMatrix();
    }

    private void resetMatrix() {
        for (int i = 0; i < capacity; i++)
            for (int j = 0; j < capacity; j++)
                matrix[i][j] = (i == j) ? 0 : Double.POSITIVE_INFINITY;
    }

    public void addLocation(Location location) {
        if (locations.size() == capacity) {
            System.out.println("Location limit reached.");
            return;
        }
        location.index = locations.size();
        locations.add(location);
        neighbors.add(new ArrayList<Integer>());
    }

    public boolean addRoad(int a, int b, double distance) {
        if (a < 0 || b < 0 || a >= locations.size() || b >= locations.size() || a == b || distance <= 0) {
            System.out.println("Invalid road details."); return false;
        }
        if (matrix[a][b] != Double.POSITIVE_INFINITY) {
            System.out.println("Road already exists."); return false;
        }
        neighbors.get(a).add(b);
        neighbors.get(b).add(a);
        matrix[a][b] = distance;
        matrix[b][a] = distance;
        System.out.println("Road added.");
        return true;
    }

    public boolean removeRoad(int a, int b) {
        if (a < 0 || b < 0 || a >= locations.size() || b >= locations.size() || matrix[a][b] == Double.POSITIVE_INFINITY) {
            System.out.println("Road not found or invalid indexes."); return false;
        }
        neighbors.get(a).remove(Integer.valueOf(b));
        neighbors.get(b).remove(Integer.valueOf(a));
        matrix[a][b] = Double.POSITIVE_INFINITY;
        matrix[b][a] = Double.POSITIVE_INFINITY;
        System.out.println("Road removed.");
        return true;
    }

    public boolean removeLocation(int index) {
        if (index < 0 || index >= locations.size()) return false;
        locations.remove(index);
        ArrayList<ArrayList<Integer>> old = neighbors;
        neighbors = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < locations.size(); i++) neighbors.add(new ArrayList<Integer>());
        double[][] oldMatrix = matrix;
        resetMatrix();
        for (int i = 0; i < old.size(); i++) {
            if (i == index) continue;
            int newI = (i > index) ? i - 1 : i;
            for (int j : old.get(i)) {
                if (j == index || i > j) continue;
                int newJ = (j > index) ? j - 1 : j;
                neighbors.get(newI).add(newJ);
                neighbors.get(newJ).add(newI);
                matrix[newI][newJ] = oldMatrix[i][j];
                matrix[newJ][newI] = oldMatrix[i][j];
            }
        }
        for (int i = 0; i < locations.size(); i++) locations.get(i).index = i;
        return true;
    }

    public void displayAdjList() {
        System.out.println("\nADJACENCY LIST");
        for (int i = 0; i < locations.size(); i++) {
            System.out.print(locations.get(i).name + " -> ");
            for (int j : neighbors.get(i)) System.out.print(locations.get(j).name + " (" + matrix[i][j] + " km), ");
            System.out.println();
        }
    }

    public void displayAdjMatrix() {
        System.out.println("\nADJACENCY MATRIX");
        System.out.printf("%-18s", "");
        for (Location l : locations) System.out.printf("%-13s", l.name);
        System.out.println();
        for (int i = 0; i < locations.size(); i++) {
            System.out.printf("%-18s", locations.get(i).name);
            for (int j = 0; j < locations.size(); j++) {
                if (Double.isInfinite(matrix[i][j])) System.out.printf("%-13s", "INF");
                else System.out.printf("%-13.1f", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public int getLocationCount() { return locations.size(); }
    public int getRoadCount() {
        int count = 0;
        for (ArrayList<Integer> list : neighbors) count += list.size();
        return count / 2;
    }
    public String busiestJunction() {
        if (locations.size() == 0) return "No locations";
        int best = 0;
        for (int i = 1; i < neighbors.size(); i++) if (neighbors.get(i).size() > neighbors.get(best).size()) best = i;
        return locations.get(best).name + " (" + neighbors.get(best).size() + " roads)";
    }
    public ArrayList<Integer> getNeighbors(int index) { return neighbors.get(index); }
    public String getLocationName(int index) { return locations.get(index).name; }
    public String getLocationType(int index) { return locations.get(index).type; }
    public Location getLocation(int index) { return locations.get(index); }
    public double getDistance(int a, int b) { return matrix[a][b]; }
}
