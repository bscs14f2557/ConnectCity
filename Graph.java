

import java.util.ArrayList;

public class Graph {

    private ArrayList<Location> locations;
    private ArrayList<ArrayList<Edge>> adjList;
    private double[][] adjMatrix;

    private int roadCount;

    
    public static class Edge {

        public int destination;
        public double weight;

        public Edge(int destination, double weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    
    public Graph() {

        locations = new ArrayList<>();
        adjList = new ArrayList<>();

        adjMatrix = new double[100][100];

        roadCount = 0;

        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 100; j++) {

                adjMatrix[i][j] = (i == j) ? 0 : -1;
            }
        }
    }


    public void addLocation(String name, String type) {

        if (getIndex(name) != -1) {
            System.out.println("Location already exists!");
            return;
        }

        locations.add(new Location(name, type));
        adjList.add(new ArrayList<>());

    }

  
    public int getIndex(String name) {

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

 
    public void addRoad(String from, String to, double distance) {

        int u = getIndex(from);
        int v = getIndex(to);

        if (u == -1 || v == -1 || u == v || distance <= 0) {
            System.out.println("Invalid road!");
            return;
        }

        if (adjMatrix[u][v] != -1) {
            System.out.println("Road already exists!");
            return;
        }

        adjList.get(u).add(new Edge(v, distance));
        adjList.get(v).add(new Edge(u, distance));

        adjMatrix[u][v] = distance;
        adjMatrix[v][u] = distance;

        roadCount++;
    }

    public void removeRoad(String from, String to) {

        int u = getIndex(from);
        int v = getIndex(to);

        if (u == -1 || v == -1 || adjMatrix[u][v] == -1) {
            System.out.println("Road not found!");
            return;
        }

        adjList.get(u).removeIf(e -> e.destination == v);
        adjList.get(v).removeIf(e -> e.destination == u);

        adjMatrix[u][v] = -1;
        adjMatrix[v][u] = -1;

        roadCount--;

        System.out.println("Road removed successfully!");
    }

   
    public void displayAdjList() {

        System.out.println("\n--- ADJACENCY LIST ---");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(locations.get(i).getName() + " -> ");

            for (Edge e : adjList.get(i)) {

                System.out.print(
                    locations.get(e.destination).getName()
                    + "(" + e.weight + " km), "
                );
            }

            System.out.println();
        }
    }

 
    public void displayAdjMatrix() {

        System.out.println("\n--- ADJACENCY MATRIX ---");

        System.out.print("       ");

        for (Location l : locations) {
            System.out.printf("%-15s", l.getName());
        }

        System.out.println();

        for (int i = 0; i < locations.size(); i++) {

            System.out.printf("%-7s", locations.get(i).getName());

            for (int j = 0; j < locations.size(); j++) {

                if (adjMatrix[i][j] == -1) {
                    System.out.printf("%-15s", "INF");
                } else {
                    System.out.printf("%-15.1f", adjMatrix[i][j]);
                }
            }

            System.out.println();
        }
    }


    public void displayCityInfo() {

        System.out.println("\nTotal Locations: " + locations.size());
        System.out.println("Total Roads: " + roadCount);

        int maxRoads = -1;
        int busiest = -1;

        for (int i = 0; i < locations.size(); i++) {

            int degree = adjList.get(i).size();

            if (degree > maxRoads) {
                maxRoads = degree;
                busiest = i;
            }
            displayBusiestJunction();
        }

        if (busiest != -1) {

            System.out.println(
                "Busiest Junction: "
                + locations.get(busiest).getName()
            );

            System.out.println("Connected Roads: " + maxRoads);
        }
    }

   
    public int getLocationCount() {
        return locations.size();
    }

    public int getRoadCount() {
        return roadCount;
    }

    public Location getLocation(int index) {
        return locations.get(index);
    }

    public ArrayList<Edge> getNeighbors(int index) {
        return adjList.get(index);
    }

    public double getDistance(int i, int j) {
        return adjMatrix[i][j];
    }
 
    public void BFS(String startLocation) {

        int start = getIndex(startLocation);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        boolean[] visited = new boolean[locations.size()];

        ArrayList<Integer> queue = new ArrayList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\n--- BFS TRAVERSAL ---");

        while (!queue.isEmpty()) {

            int current = queue.remove(0);

            System.out.print(locations.get(current).getName() + " -> ");

            for (Edge e : adjList.get(current)) {

                int neighbor = e.destination;

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    queue.add(neighbor);

                }
            }
        }

        System.out.println("END");
    }



    public void DFS(String startLocation) {

        int start = getIndex(startLocation);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        boolean[] visited = new boolean[locations.size()];

        System.out.println("\n--- DFS TRAVERSAL ---");

        DFSHelper(start, visited);

        System.out.println("END");
    }


 
    private void DFSHelper(int current, boolean[] visited) {

        visited[current] = true;

        System.out.print(locations.get(current).getName() + " -> ");

        for (Edge e : adjList.get(current)) {

            int neighbor = e.destination;

            if (!visited[neighbor]) {

                DFSHelper(neighbor, visited);

            }
        }
    }


public void kruskalMST() {

    System.out.println("\n--- KRUSKAL'S ALGORITHM ---");

    int n = locations.size();

    if (n == 0) {
        System.out.println("No locations available!");
        return;
    }

    MinHeap heap = new MinHeap();

    for (int i = 0; i < n; i++) {
        for (Edge e : adjList.get(i)) {
            if (i < e.destination) {
                heap.insert(i, e.destination, e.weight);
            }
        }
    }

    DisjointSet ds = new DisjointSet(n);

    int selectedRoads = 0;
    double totalCost = 0;

    System.out.println("\n--- ROAD SELECTION DETAILS ---");

    while (!heap.isEmpty() && selectedRoads < n - 1) {

        MinHeap.HeapNode road = heap.extractMin();

        int u = road.source;
        int v = road.destination;

        if (ds.find(u) != ds.find(v)) {

            ds.union(u, v);

            System.out.println(
                locations.get(u).getName() + " - "
                + locations.get(v).getName()
                + " : " + road.weight + " km"
                + " --> ACCEPTED (No cycle)"
            );

            totalCost += road.weight;
            selectedRoads++;

        } else {

            System.out.println(
                locations.get(u).getName() + " - "
                + locations.get(v).getName()
                + " : " + road.weight + " km"
                + " --> REJECTED (Creates cycle)"
            );
        }
    }

    if (selectedRoads != n - 1) {
        System.out.println("Network is disconnected! MST not possible.");
        return;
    }

    System.out.println("\nTotal Roads Selected: " + selectedRoads);
    System.out.println("Total Fibre Network Cost: " + totalCost + " km");
}

public void primMST(String startLocation) {

    System.out.println("\n--- PRIM'S ALGORITHM ---");

    int n = locations.size();

    if (n == 0) {
        System.out.println("No locations available!");
        return;
    }

    int start = getIndex(startLocation);

    if (start == -1) {
        System.out.println("Starting location not found!");
        return;
    }

    boolean[] visited = new boolean[n];

    MinHeap heap = new MinHeap();

    visited[start] = true;

    for (Edge e : adjList.get(start)) {
        heap.insert(start, e.destination, e.weight);
    }

    int selectedRoads = 0;
    double totalCost = 0;

    while (!heap.isEmpty() && selectedRoads < n - 1) {

        MinHeap.HeapNode road = heap.extractMin();

        int u = road.source;
        int v = road.destination;

        if (visited[v]) {
            continue;
        }

        visited[v] = true;

        System.out.println(
            locations.get(u).getName() + " - "
            + locations.get(v).getName()
            + " : " + road.weight + " km"
        );

        totalCost += road.weight;
        selectedRoads++;

        for (Edge e : adjList.get(v)) {

            if (!visited[e.destination]) {
                heap.insert(v, e.destination, e.weight);
            }
        }
    }

    if (selectedRoads != n - 1) {
        System.out.println("Network is disconnected! MST not possible.");
        return;
    }

    System.out.println("Total Fibre Network Cost: " + totalCost + " km");
}

public void dijkstra(String startLocation, String endLocation) {

    System.out.println("\n--- EMERGENCY DISPATCH ---");

    int n = locations.size();

    int start = getIndex(startLocation);
    int end = getIndex(endLocation);

    if (start == -1 || end == -1) {
        System.out.println("Invalid starting or destination location!");
        return;
    }

    double[] distance = new double[n];

    int[] parent = new int[n];

    boolean[] visited = new boolean[n];

    for (int i = 0; i < n; i++) {
        distance[i] = Double.MAX_VALUE;
        parent[i] = -1;
    }

    distance[start] = 0;

    for (int count = 0; count < n; count++) {

        int current = -1;
        double minDistance = Double.MAX_VALUE;

      
        for (int i = 0; i < n; i++) {

            if (!visited[i] && distance[i] < minDistance) {

                minDistance = distance[i];
                current = i;
            }
        }

        if (current == -1) {
            break;
        }

        visited[current] = true;

        if (current == end) {
            break;
        }

        // Check neighboring locations
        for (Edge e : adjList.get(current)) {

            int neighbor = e.destination;

            if (!visited[neighbor]) {

                double newDistance =
                    distance[current] + e.weight;

                if (newDistance < distance[neighbor]) {

                    distance[neighbor] = newDistance;

                    parent[neighbor] = current;
                }
            }
        }
    }

    if (distance[end] == Double.MAX_VALUE) {

        System.out.println("No route available!");
        return;
    }

    // Display shortest route
    ArrayList<Integer> path = new ArrayList<>();

    int current = end;

    while (current != -1) {

        path.add(0, current);

        current = parent[current];
    }

    System.out.println("\nShortest Route:");

    for (int i = 0; i < path.size(); i++) {

        System.out.print(
            locations.get(path.get(i)).getName()
        );

        if (i < path.size() - 1) {
            System.out.print(" -> ");
        }
    }

    System.out.println();

    System.out.println(
        "Minimum Distance: " + distance[end] + " km"
    );
}
public double nearestHospitalDispatch(String emergencyLocation) {

    int end = getIndex(emergencyLocation);

    if (end == -1) {
        System.out.println("Emergency location not found!");
        return -1;
    }

    double bestDistance = Double.MAX_VALUE;
    int bestHospital = -1;
    int[] bestParent = null;

    int n = locations.size();

    for (int h = 0; h < n; h++) {

        if (!locations.get(h).getType().equalsIgnoreCase("H")) {
            continue;
        }

        double[] dist = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        java.util.Arrays.fill(dist, Double.MAX_VALUE);
        java.util.Arrays.fill(parent, -1);

        dist[h] = 0;

        for (int count = 0; count < n; count++) {

            int current = -1;
            double min = Double.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] < min) {
                    min = dist[i];
                    current = i;
                }
            }

            if (current == -1) break;

            visited[current] = true;

            for (Edge e : adjList.get(current)) {
                int next = e.destination;

                if (!visited[next] &&
                    dist[current] + e.weight < dist[next]) {

                    dist[next] = dist[current] + e.weight;
                    parent[next] = current;
                }
            }
        }

        if (dist[end] < bestDistance) {
            bestDistance = dist[end];
            bestHospital = h;
            bestParent = parent;
        }
    }

    if (bestHospital == -1 || bestDistance == Double.MAX_VALUE) {
        System.out.println("No hospital can reach this location!");
        return -1;
    }

    ArrayList<Integer> path = new ArrayList<>();

    for (int at = end; at != -1; at = bestParent[at]) {
        path.add(0, at);
    }

    System.out.println("\nNearest Hospital: "
            + locations.get(bestHospital).getName());

    System.out.println("Emergency Route:");

    for (int i = 0; i < path.size(); i++) {
        System.out.print(locations.get(path.get(i)).getName());

        if (i < path.size() - 1) System.out.print(" -> ");
    }

    System.out.println("\nMinimum Distance: " + bestDistance + " km");

    return bestDistance;
}
public void floydWarshall() {

    System.out.println("\n--- FLOYD-WARSHALL ---");

    int n = locations.size();

    double[][] dist = new double[n][n];

  
    for (int i = 0; i < n; i++) {

        for (int j = 0; j < n; j++) {

            if (adjMatrix[i][j] == -1) {
                dist[i][j] = Double.MAX_VALUE;
            } else {
                dist[i][j] = adjMatrix[i][j];
            }
        }
    }

    // Floyd-Warshall algorithm
    for (int k = 0; k < n; k++) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (dist[i][k] != Double.MAX_VALUE
                        && dist[k][j] != Double.MAX_VALUE) {

                    double newDistance =
                        dist[i][k] + dist[k][j];

                    if (newDistance < dist[i][j]) {
                        dist[i][j] = newDistance;
                    }
                }
            }
        }
    }

  
    System.out.println("\nAll-Pairs Shortest Distance Matrix:");

    System.out.printf("%-20s", "Location");

    for (Location location : locations) {
        System.out.printf("%-18s", location.getName());
    }

    System.out.println();

    for (int i = 0; i < n; i++) {

        System.out.printf("%-20s", locations.get(i).getName());

        for (int j = 0; j < n; j++) {

            if (dist[i][j] == Double.MAX_VALUE) {
                System.out.printf("%-18s", "INF");
            } else {
                System.out.printf("%-18.1f", dist[i][j]);
            }
        }

        System.out.println();
    }
}
public void shortestPathBetween(String source, String destination) {

    int start = getIndex(source);
    int end = getIndex(destination);

    if (start == -1 || end == -1) {
        System.out.println("Location not found!");
        return;
    }

    int n = locations.size();

    double[] dist = new double[n];
    int[] parent = new int[n];
    boolean[] visited = new boolean[n];

    java.util.Arrays.fill(dist, Double.MAX_VALUE);
    java.util.Arrays.fill(parent, -1);

    dist[start] = 0;

    for (int count = 0; count < n; count++) {

        int current = -1;
        double min = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (!visited[i] && dist[i] < min) {
                min = dist[i];
                current = i;
            }
        }

        if (current == -1) break;

        visited[current] = true;

        for (Edge e : adjList.get(current)) {
            int next = e.destination;

            if (!visited[next] &&
                dist[current] + e.weight < dist[next]) {

                dist[next] = dist[current] + e.weight;
                parent[next] = current;
            }
        }
    }

    if (dist[end] == Double.MAX_VALUE) {
        System.out.println("No route available!");
        return;
    }

    ArrayList<Integer> path = new ArrayList<>();

    for (int at = end; at != -1; at = parent[at]) {
        path.add(0, at);
    }

    System.out.println("\nShortest Path:");

    for (int i = 0; i < path.size(); i++) {
        System.out.print(locations.get(path.get(i)).getName());

        if (i < path.size() - 1) System.out.print(" -> ");
    }

    System.out.println("\nDistance: " + dist[end] + " km");
}

public void planFireStation() {

    int n = locations.size();

    if (n == 0) {
        System.out.println("No locations available!");
        return;
    }

    double[][] dist = new double[n][n];

    // Initialize distances
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {

            if (i == j) {
                dist[i][j] = 0;
            } else if (adjMatrix[i][j] != -1) {
                dist[i][j] = adjMatrix[i][j];
            } else {
                dist[i][j] = Double.MAX_VALUE;
            }
        }
    }
    for (int k = 0; k < n; k++) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (dist[i][k] != Double.MAX_VALUE &&
                    dist[k][j] != Double.MAX_VALUE &&
                    dist[i][k] + dist[k][j] < dist[i][j]) {

                    dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }
    }

    double minimumMaximum = Double.MAX_VALUE;
    int bestLocation = -1;

    for (int i = 0; i < n; i++) {

        double maximumDistance = 0;

        for (int j = 0; j < n; j++) {

            if (dist[i][j] == Double.MAX_VALUE) {
                maximumDistance = Double.MAX_VALUE;
                break;
            }

            if (dist[i][j] > maximumDistance) {
                maximumDistance = dist[i][j];
            }
        }

        if (maximumDistance < minimumMaximum) {
            minimumMaximum = maximumDistance;
            bestLocation = i;
        }
    }

    System.out.println("\n--- FIRE STATION RECOMMENDATION ---");

    if (bestLocation == -1 ||
        minimumMaximum == Double.MAX_VALUE) {

        System.out.println("Network is disconnected!");
        return;
    }

    System.out.println("Recommended Location: "
            + locations.get(bestLocation).getName());

    System.out.println("Maximum Distance to Any Location: "
            + minimumMaximum + " km");
}

public void displayLocationDetails(String name) {
    int index = getIndex(name);

    if (index == -1) {
        System.out.println("Location not found in city map!");
        return;
    }

    Location loc = locations.get(index);

    System.out.println("\n--- LOCATION DETAILS ---");
    loc.displayDetails();

    System.out.println("Connected Roads:");

    if (adjList.get(index).isEmpty()) {
        System.out.println("No connected roads.");
    } else {
        for (Edge e : adjList.get(index)) {
            String neighbor = locations.get(e.destination).getName();

            System.out.println(
                neighbor + " - " + e.weight + " km"
            );
        }
    }
}
public void displayBusiestJunction() {

    int maxRoads = 0;
    int busiestIndex = -1;

    for (int i = 0; i < locations.size(); i++) {

        int roads = adjList.get(i).size();

        if (roads > maxRoads) {
            maxRoads = roads;
            busiestIndex = i;
        }
    }

    if (busiestIndex != -1) {
        System.out.println("\n--- BUSIEST JUNCTION ---");
        System.out.println("Location: "
                + locations.get(busiestIndex).getName());
        System.out.println("Connected Roads: " + maxRoads);
    }
}
public void checkConnectivity() {

    boolean[] visited = new boolean[locations.size()];
    int components = 0;

    System.out.println("\n--- NETWORK CONNECTIVITY ---");

    for (int i = 0; i < locations.size(); i++) {

        if (!visited[i]) {
            components++;
            System.out.print("Component " + components + ": ");

            ArrayList<Integer> queue = new ArrayList<>();
            queue.add(i);
            visited[i] = true;

            while (!queue.isEmpty()) {
                int current = queue.remove(0);

                System.out.print(locations.get(current).getName() + " ");

                for (Edge e : adjList.get(current)) {
                    if (!visited[e.destination]) {
                        visited[e.destination] = true;
                        queue.add(e.destination);
                    }
                }
            }

            System.out.println();
        }
    }

    if (components == 1) {
        System.out.println("Network is Connected!");
    } else {
        System.out.println("Network is Disconnected!");
        System.out.println("Total Components: " + components);
    }
}
public void fewestRoads(String start, String end) {

    int s = getIndex(start);
    int d = getIndex(end);

    if (s == -1 || d == -1) {
        System.out.println("Location not found!");
        return;
    }

    int[] parent = new int[locations.size()];
    java.util.Arrays.fill(parent, -1);

    boolean[] visited = new boolean[locations.size()];
    ArrayList<Integer> queue = new ArrayList<>();

    queue.add(s);
    visited[s] = true;

    while (!queue.isEmpty()) {

        int current = queue.remove(0);

        if (current == d) break;

        for (Edge e : adjList.get(current)) {
            if (!visited[e.destination]) {
                visited[e.destination] = true;
                parent[e.destination] = current;
                queue.add(e.destination);
            }
        }
    }

    if (!visited[d]) {
        System.out.println("No route exists!");
        return;
    }

    ArrayList<Integer> path = new ArrayList<>();

    for (int at = d; at != -1; at = parent[at]) {
        path.add(0, at);
    }

    System.out.println("\nFewest-Roads Route:");

    for (int i = 0; i < path.size(); i++) {
        System.out.print(locations.get(path.get(i)).getName());

        if (i < path.size() - 1) System.out.print(" -> ");
    }

    System.out.println("\nNumber of Roads: " + (path.size() - 1));
}

}
