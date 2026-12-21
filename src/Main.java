import java.util.Scanner;

public class Main {
    private static int chooseLocation(Scanner input, CityGraph graph, String message) {
        for (int i = 0; i < graph.getLocationCount(); i++) System.out.println(i + " - " + graph.getLocationName(i));
        System.out.print(message);
        return input.nextInt();
    }
    private static void rebuildHash(CityGraph graph, HashTable hash) {
        hash.clear();
        for (int i = 0; i < graph.getLocationCount(); i++) hash.insert(graph.getLocation(i));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CityGraph graph = new CityGraph(20);
        HashTable hash = new HashTable(31);
        try { CityFileLoader.loadCity("data/city.txt", graph, hash); }
        catch (Exception e) { System.out.println("File error: " + e.getMessage()); input.close(); return; }
        int choice;
        do {
            System.out.println("\n===== SMART CITY NETWORK PLANNER =====");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS and DFS)");
            System.out.println("4. Fibre Network Planner (Kruskal and Prim)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            if (choice == 1) {
                System.out.println("1 Search  2 Add  3 Delete  4 Display hash table");
                int option = input.nextInt();
                if (option == 1) {
                    System.out.print("Enter location name: ");
                    Location found = hash.search(input.next());
                    if (found == null) System.out.println("Location not found.");
                    else {
                        System.out.println(found);
                        System.out.println("Connected roads:");
                        for (int x : graph.getNeighbors(found.index)) System.out.println(graph.getLocationName(x) + " - " + graph.getDistance(found.index, x) + " km");
                    }
                } else if (option == 2) {
                    System.out.print("New name (use underscore instead of spaces): "); String name = input.next();
                    if (hash.search(name) != null) System.out.println("This location already exists.");
                    else {
                        System.out.print("Type H for hospital or N for normal: "); String type = input.next();
                        if (!type.equalsIgnoreCase("H") && !type.equalsIgnoreCase("N")) System.out.println("Invalid type.");
                        else { Location l = new Location(name, type.toUpperCase(), graph.getLocationCount()); graph.addLocation(l); hash.insert(l); System.out.println("Location added. You can connect it using Add Road."); }
                    }
                } else if (option == 3) {
                    int index = chooseLocation(input, graph, "Index to delete: ");
                    if (graph.removeLocation(index)) { rebuildHash(graph, hash); System.out.println("Location deleted."); }
                    else System.out.println("Invalid index.");
                } else if (option == 4) hash.display();
                else System.out.println("Invalid option.");
            } else if (choice == 2) {
                System.out.println("1 Adjacency list  2 Adjacency matrix  3 Statistics  4 Add road  5 Remove road");
                int option = input.nextInt();
                if (option == 1) graph.displayAdjList();
                else if (option == 2) graph.displayAdjMatrix();
                else if (option == 3) System.out.println("Locations: " + graph.getLocationCount() + "\nRoads: " + graph.getRoadCount() + "\nBusiest junction: " + graph.busiestJunction());
                else if (option == 4) { int a = chooseLocation(input, graph, "First location index: "); int b = chooseLocation(input, graph, "Second location index: "); System.out.print("Distance in km: "); graph.addRoad(a, b, input.nextDouble()); }
                else if (option == 5) { int a = chooseLocation(input, graph, "First location index: "); int b = chooseLocation(input, graph, "Second location index: "); graph.removeRoad(a, b); }
                else System.out.println("Invalid option.");
            } else if (choice == 3) {
                GraphAlgorithms algorithms = new GraphAlgorithms(graph);
                int start = chooseLocation(input, graph, "Starting location: ");
                algorithms.BFS(start); algorithms.DFS(start); algorithms.checkConnectivity();
                int a = chooseLocation(input, graph, "Fewest-road route start: ");
                int b = chooseLocation(input, graph, "Destination: "); algorithms.fewestRoads(a, b);
            } else if (choice == 4) {
                MSTAlgorithms mst = new MSTAlgorithms(graph);
                System.out.println("1 Kruskal  2 Prim"); int option = input.nextInt();
                if (option == 1) mst.kruskal();
                else if (option == 2) mst.prim(chooseLocation(input, graph, "Central office index: "));
                else System.out.println("Invalid option.");
            } else if (choice == 5) {
                System.out.println("Hospitals:");
                for (int i = 0; i < graph.getLocationCount(); i++) if (graph.getLocationType(i).equalsIgnoreCase("H")) System.out.println(i + " - " + graph.getLocationName(i));
                int emergency = chooseLocation(input, graph, "Emergency location index: ");
                Dijkstra dijkstra = new Dijkstra(graph);
                double old = dijkstra.dispatchAmbulance(emergency);
                if (old >= 0) {
                    System.out.print("Close a road? (1 yes / 0 no): ");
                    if (input.nextInt() == 1) { int a = chooseLocation(input, graph, "First road endpoint: "); int b = chooseLocation(input, graph, "Second road endpoint: "); dijkstra.closeRoad(a, b, emergency); }
                }
            } else if (choice == 6) {
                FloydWarshall fw = new FloydWarshall(graph);
                fw.displayDistanceTable();
                int a = chooseLocation(input, graph, "Path start: ");
                int b = chooseLocation(input, graph, "Path destination: ");
                fw.showShortestPath(a, b); fw.recommendFireStation();
            } else if (choice == 0) System.out.println("Goodbye!");
            else System.out.println("Invalid menu choice.");
        } while (choice != 0);
        input.close();
    }
}
