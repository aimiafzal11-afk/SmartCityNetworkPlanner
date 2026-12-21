public class Location {
    String name;
    String type;
    int index;

    public Location(String name, String type, int index) {
        this.name = name;
        this.type = type;
        this.index = index;
    }

    public String toString() {
        return "Name: " + name + ", Type: " + type + ", Index: " + index;
    }
}
