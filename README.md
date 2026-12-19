# Smart City Network Planner

## Project Overview
Smart City Network Planner is a Java-based console application developed to manage and analyze a smart city's road and network infrastructure using Data Structures and Algorithms.

## Project Features
- Location Directory: Uses a custom Hash Table with Separate Chaining for adding, deleting and searching locations, displaying buckets, collision count and load factor.
- City Map: Add/remove roads, adjacency list and matrix, busiest junction.
- Network Check: BFS, DFS, connectivity check and fewest roads between locations.
- Fibre Network Planner: Kruskal and Prim with custom MinHeap and Disjoint Set.
- Emergency Dispatch: Nearest hospital, shortest route and road closure recalculation.
- Fire Station Planner: Floyd-Warshall, shortest path between selected locations and minimax fire station recommendation.
## Technologies
- Java
- Eclipse IDE
- Data Structures and Algorithms

## How to Run
1. Open the project in Eclipse IDE.
2. Ensure `data/city.txt` exists in the project folder.
3. Open `Main.java`.
4. Run the program.
5. Select an option from the console menu.

## Algorithms and Time Complexities

| Algorithm | Time Complexity |
|---|---|
| Custom Hash Table Search | O(1) average, O(n) worst |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal | O(E log E) |
| Prim (using MinHeap) | O(E log E) |
| Dijkstra | O(V² + E) |
| Floyd-Warshall | O(V³) |

## Fire Station Recommendation
The program recommends a location by minimizing the maximum shortest-path distance to all other city locations (Minimax approach).

![City Graph](screenshots/City_Graph.png)
## Project Screenshots

Screenshots of all six modules are included in the screenshots folder.

- Location Directory (Search, Add Location, Delete Location, Hash Table)
- City Map
- Network Check
- Fibre Network Planner
- Emergency Dispatch
- Fire Station Planner
## Developed For
BS Computer Science — Data Structures Lab Mini Project

**Project Title:** Smart City Network Planner(ConnectCity)