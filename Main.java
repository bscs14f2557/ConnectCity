
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
	static LocationDirectory directory = new LocationDirectory();
    static Graph city = new Graph();
    static Scanner input = new Scanner(System.in);

    public static void loadCity() {

        try {

        	File file = new File("data/city.txt");


        	BufferedReader br = new BufferedReader(new FileReader(file));

            String firstLine = br.readLine();

            String[] counts = firstLine.trim().split("\\s+");

            int totalLocations = Integer.parseInt(counts[0]);
            int totalRoads = Integer.parseInt(counts[1]);

         // Read locations
            for (int i = 0; i < totalLocations; i++) {

                String line = br.readLine();
                String[] data = line.trim().split("\\s+");

                Location location = new Location(data[0], data[1]);

                city.addLocation(data[0], data[1]);

                int graphIndex = city.getLocationCount() - 1;

                directory.addLocation(location, graphIndex);
            }
            // Read roads
            for (int i = 0; i < totalRoads; i++) {

                String line = br.readLine();

                String[] data = line.trim().split("\\s+");

                String from = data[0];
                String to = data[1];

                double distance = Double.parseDouble(data[2]);

                city.addRoad(from, to, distance);
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error: city.txt file not found!");

        } catch (Exception e) {

            System.out.println("Error in city file: " + e.getMessage());
        }
    }

   
    public static void showMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("          CONNECT CITY");
            System.out.println("   SMART CITY NETWORK PLANNER");
            System.out.println("================================");

            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice (enter number 0-6): ");

            choice = input.nextInt();

            switch (choice) {

                
               


case 1: {
    int directoryChoice;

    do {
        System.out.println("\n--- LOCATION DIRECTORY ---");
        System.out.println("1. Search Location");
        System.out.println("2. Display All Locations");
        System.out.println("3. Add New Location");
        System.out.println("4. Delete Location");
        System.out.println("5. Display Hash Table");
        System.out.println("0. Back to Main Menu");
        System.out.print("Enter choice (enter number 0-5): ");

        directoryChoice = input.nextInt();
        input.nextLine();

        switch (directoryChoice) {
            case 1:
                System.out.print("Enter location name: ");
                String searchName = input.nextLine();

                Location found = directory.searchLocation(searchName);

                if (found != null) {

                    int graphIndex = directory.searchGraphIndex(searchName);

                    System.out.println("Graph Index: " + graphIndex);

                    city.displayLocationDetails(searchName);

                } else {
                    System.out.println("Location not found!");
                }
                break;

            case 2:
                directory.displayAllLocations();
                break;

            case 3:
                System.out.print("Enter new location name: ");
                String newName = input.nextLine();

                System.out.print("Enter type (H/N): ");
                String newType = input.nextLine();

                directory.addNewLocation(newName, newType);
                break;

            case 4:
                System.out.print("Enter location name to delete: ");
                String deleteName = input.nextLine();

                directory.deleteLocation(deleteName);
                break;

            case 5:
                directory.displayHashTable();
                break;

            case 0:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice!");
        }

    } while (directoryChoice != 0);

    break;
}



                case 2:

                    city.displayAdjList();

                    city.displayAdjMatrix();

                    city.displayCityInfo();

                    break;

                case 3: {

                    int networkChoice;

                    do {
                        System.out.println("\n--- NETWORK CHECK ---");
                        System.out.println("1. BFS Traversal");
                        System.out.println("2. DFS Traversal");
                        System.out.println("3. Check Network Connectivity");
                        System.out.println("4. Fewest Roads Between Locations");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter choice (enter number 0-4): ");

                        networkChoice = input.nextInt();
                        input.nextLine();

                        switch (networkChoice) {

                            case 1:
                            	System.out.print("Enter starting location name (e.g. City_Hospital): ");
                                String bfsStart = input.nextLine();
                                city.BFS(bfsStart);
                                break;

                            case 2:
                            	System.out.print("Enter starting location name (e.g. City_Hospital): ");
                                String dfsStart = input.nextLine();
                                city.DFS(dfsStart);
                                break;

                            case 3:
                                city.checkConnectivity();
                                break;

                            case 4:
                            	System.out.print("Enter starting location name (e.g. City_Hospital): ");
                                String start = input.nextLine();

                                System.out.print("Enter destination: ");
                                String end = input.nextLine();

                                city.fewestRoads(start, end);
                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (networkChoice != 0);

                    break;
                }

                case 4:



    int fibreChoice;

    do {

        System.out.println("\n--- FIBRE NETWORK PLANNER ---");
        System.out.println("1. Kruskal's Algorithm");
        System.out.println("2. Prim's Algorithm");
        System.out.println("0. Back to Main Menu");

        System.out.print("Enter choice (enter number 0-2): ");

        fibreChoice = input.nextInt();
        input.nextLine();

        switch (fibreChoice) {

            case 1:
                city.kruskalMST();
                break;

            case 2:
            	System.out.print("Enter starting location name (e.g. City_Hospital): ");
                String start = input.nextLine();

                city.primMST(start);
                break;

            case 0:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice!");
        }

    } while (fibreChoice != 0);

    break;


                case 5: {

                    System.out.println("\n--- EMERGENCY DISPATCH ---");

                    input.nextLine();

                    System.out.print("Enter emergency location name (e.g. Airport): ");
                    String emergency = input.nextLine();

                    double oldDistance =
                            city.nearestHospitalDispatch(emergency);

                    if (oldDistance == -1) break;

                    System.out.print("\nClose a road? (yes/no): ");
                    String answer = input.nextLine();

                    if (answer.equalsIgnoreCase("yes")) {

                    	System.out.print("Enter first location name of road (e.g. General_Hospital): ");
                        String from = input.nextLine();

                        System.out.print("Enter second location name of road (e.g. Sector_F): ");
                        String to = input.nextLine();

                        city.removeRoad(from, to);

                        System.out.println("\n--- AFTER ROAD CLOSURE ---");

                        double newDistance =
                                city.nearestHospitalDispatch(emergency);

                        if (newDistance != -1) {
                            System.out.println("Extra Distance: "
                                    + (newDistance - oldDistance) + " km");
                        }
                    }

                    break;
                }


                case 6:
                {
                    int fireChoice;

                    do {
                        System.out.println("\n--- FIRE STATION PLANNER ---");
                        System.out.println("1. Floyd-Warshall (All-Pairs Shortest Distances)");
                        System.out.println("2. Recommend Fire Station Location");
                        System.out.println("3. Shortest Path Between Two Locations");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Enter choice (enter number 0-3): ");

                        fireChoice = input.nextInt();
                        input.nextLine();

                        switch (fireChoice) {
                            case 1:
                                city.floydWarshall();
                                break;

                            case 2:
                                city.planFireStation();
                                break;
                            case 3:
                            	System.out.print("Enter starting location name (e.g. City_Hospital): ");
                                String from = input.nextLine();

                                System.out.print("Enter destination location name (e.g. Airport): ");                                String to = input.nextLine();

                                city.shortestPathBetween(from, to);
                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (fireChoice != 0);

                    break;
                }

                case 0:
                    System.out.println("Thank you for using Connect City!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);
    }

    public static void main(String[] args) {

        loadCity();

        showMenu();
    }
}

