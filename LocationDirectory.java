
import java.util.ArrayList;

public class LocationDirectory {

    private static final int SIZE = 20;

    private ArrayList<Location>[] table;
    private ArrayList<Integer>[] graphIndices;
    private int totalLocations;
    private int collisions;

    @SuppressWarnings("unchecked")
    public LocationDirectory() {
        table = new ArrayList[SIZE];
        graphIndices = new ArrayList[SIZE];

        for (int i = 0; i < SIZE; i++) {
            table[i] = new ArrayList<Location>();
            graphIndices[i] = new ArrayList<Integer>();
        }

        totalLocations = 0;
        collisions = 0;
    }

    // Custom Hash Function
    private int hashFunction(String name) {
        int hash = 0;

        for (int i = 0; i < name.length(); i++) {
            hash = (hash + name.charAt(i)) % SIZE;
        }

        return hash;
    }

   
    public void addLocation(Location location, int graphIndex) {

        int index = hashFunction(location.getName());

        for (Location item : table[index]) {
            if (item.getName().equalsIgnoreCase(location.getName())) {
                return;
            }
        }

        if (!table[index].isEmpty()) {
            collisions++;
        }

        table[index].add(location);
        graphIndices[index].add(graphIndex);
        totalLocations++;
    }

    
    public Location searchLocation(String name) {
        int index = hashFunction(name);

        for (Location item : table[index]) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }

        return null;
    }
    
    public int searchGraphIndex(String name) {

        int index = hashFunction(name);

        for (int i = 0; i < table[index].size(); i++) {

            if (table[index].get(i).getName()
                    .equalsIgnoreCase(name)) {

                return graphIndices[index].get(i);
            }
        }

        return -1;
    }

    public void addNewLocation(String name, String type) {

        if (searchLocation(name) != null) {
            System.out.println("Location already exists!");
            return;
        }

        Location location = new Location(name, type);

        addLocation(location, -1);
    }

    public void deleteLocation(String name) {

        int index = hashFunction(name);

        for (int i = 0; i < table[index].size(); i++) {

            if (table[index].get(i).getName()
                    .equalsIgnoreCase(name)) {

                table[index].remove(i);
                graphIndices[index].remove(i);

                totalLocations--;

                System.out.println("Location deleted successfully!");
                return;
            }
        }

        System.out.println("Location not found!");
    }

    public void displayAllLocations() {
        System.out.println("\n--- ALL LOCATIONS ---");

        for (int i = 0; i < SIZE; i++) {
            for (Location item : table[i]) {
                item.displayDetails();
            }
        }
    }

    public void displayHashTable() {
        System.out.println("\n--- HASH TABLE ---");

        for (int i = 0; i < SIZE; i++) {
            System.out.print("Bucket " + i + ": ");

            if (table[i].isEmpty()) {
                System.out.println("Empty");
            } else {
                for (Location item : table[i]) {
                    System.out.print(item.getName() + " -> ");
                }
                System.out.println("NULL");
            }
        }

        double loadFactor = (double) totalLocations / SIZE;

        System.out.println("\nTotal Locations: " + totalLocations);
        System.out.println("Collisions: " + collisions);
        System.out.println("Load Factor: " + loadFactor);
    }

    public int getTotalLocations() {
        return totalLocations;
    }
}
