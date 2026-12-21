import java.io.File;
import java.util.Scanner;

public class CityFileLoader {
    public static void loadCity(String fileName, CityGraph graph, HashTable hash) throws Exception {
        File file = new File(fileName);
        if (!file.exists()) file = new File("SmartCityNetworkPlanner/data/city.txt");
        Scanner input = new Scanner(file);
        int locations = input.nextInt();
        int roads = input.nextInt();
        for (int i = 0; i < locations; i++) {
            String name = input.next();
            String type = input.next();
            Location location = new Location(name, type, i);
            graph.addLocation(location);
            hash.insert(location);
        }
        for (int i = 0; i < roads; i++) {
            String first = input.next();
            String second = input.next();
            double distance = input.nextDouble();
            Location a = hash.search(first);
            Location b = hash.search(second);
            if (a != null && b != null) graph.addRoad(a.index, b.index, distance);
        }
        input.close();
        System.out.println("Loaded " + locations + " locations and " + roads + " roads.");
    }
}
