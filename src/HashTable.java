import java.util.ArrayList;

// Hash table using separate chaining.
public class HashTable {
    private ArrayList<Location>[] table;
    private int size;
    private int collisions;

    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        this.size = size;
        table = new ArrayList[size];
        for (int i = 0; i < size; i++) table[i] = new ArrayList<Location>();
    }

    // Own string hash function.
    private int hash(String name) {
        int value = 0;
        for (int i = 0; i < name.length(); i++)
            value = (value * 31 + Character.toLowerCase(name.charAt(i))) % size;
        return value;
    }

    public void insert(Location location) {
        int bucket = hash(location.name);
        for (Location item : table[bucket]) {
            if (item.name.equalsIgnoreCase(location.name)) return;
        }
        if (table[bucket].size() > 0) collisions++;
        table[bucket].add(location);
    }

    public Location search(String name) {
        int bucket = hash(name);
        for (Location item : table[bucket])
            if (item.name.equalsIgnoreCase(name)) return item;
        return null;
    }

    public void delete(String name) {
        int bucket = hash(name);
        for (int i = 0; i < table[bucket].size(); i++) {
            if (table[bucket].get(i).name.equalsIgnoreCase(name)) {
                table[bucket].remove(i);
                System.out.println("Location deleted from hash table.");
                return;
            }
        }
        System.out.println("Location not found.");
    }

    public void clear() {
        for (int i = 0; i < size; i++) table[i].clear();
        collisions = 0;
    }

    public void display() {
        System.out.println("\nHASH TABLE");
        for (int i = 0; i < size; i++) {
            System.out.print(i + " : ");
            for (Location item : table[i]) System.out.print(item.name + " -> ");
            System.out.println("NULL");
        }
        int entries = 0;
        for (int i = 0; i < size; i++) entries += table[i].size();
        System.out.println("Collisions: " + collisions);
        System.out.printf("Load factor: %.2f%n", (double) entries / size);
    }
}
