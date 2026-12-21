# Smart City Network Planner

**Course:** Data Structures Lab (CS 216L)  
**Language:** Java  
**IDE:** Eclipse  
**Project type:** Console application

## Description
A Java console application that models a two-way weighted city road network. It uses a custom hash table for location lookup and graph algorithms for network analysis, low-cost fibre planning, emergency routing, and fire-station placement.

## Project structure
```text
SmartCityNetworkPlanner/
├── src/
│   ├── Main.java
│   ├── Location.java
│   ├── HashTable.java
│   ├── CityGraph.java
│   ├── CityFileLoader.java
│   ├── GraphAlgorithms.java
│   ├── DisjointSet.java
│   ├── MinHeap.java
│   ├── MSTAlgorithms.java
│   ├── Dijkstra.java
│   └── FloydWarshall.java
├── data/
│   └── city.txt
└── README.md
```

## City network diagram
The city data file contains 15 locations and 25 undirected roads. Names with underscores represent one location.

```mermaid
graph TD
 BA[Blue Area] ---|2.0| F6[F-6]
 BA ---|1.5| C[Centaurus]
 BA ---|4.0| CH[City Hospital]
 F6 ---|2.5| F7[F-7]
 F6 ---|3.0| G9[G-9]
 F7 ---|2.8| G10[G-10]
 G9 ---|1.7| G10
 G9 ---|3.5| I8[I-8]
 G10 ---|2.2| I9[I-9]
 I8 ---|1.8| I9
 I8 ---|2.4| H8[H-8]
 I9 ---|2.6| H9[H-9]
 H8 ---|1.5| H9
 H8 ---|3.0| SH[Shifa Hospital]
 H9 ---|2.0| U[University]
 C ---|2.5| U
 C ---|1.2| MM[Main Market]
 MM ---|1.8| U
 MM ---|12.0| A[Airport]
 CH ---|3.5| U
 CH ---|5.0| SH
 SH ---|2.0| U
 U ---|10.0| A
 F7 ---|5.5| I9
 G10 ---|4.0| MM
```

## How to run in Eclipse
1. Extract the ZIP file.
2. In Eclipse, choose **File → Import → Existing Projects into Workspace**.
3. Select the extracted `SmartCityNetworkPlanner` folder and finish.
4. Open `src/Main.java`.
5. Choose **Run → Run As → Java Application**.
6. Run with the project folder as the working directory so `data/city.txt` is found. If it is not found, set **Run Configurations → Arguments → Working Directory** to the project root.

The menu accepts numeric choices. Location names in the text file use underscores instead of spaces.

## Beginner-friendly code notes
The Java code uses basic classes, arrays, `ArrayList`, loops, `if/else`, and simple methods. It avoids streams, lambda expressions, advanced collections, and complicated Java syntax. The required data-structure algorithms are still implemented in the project.

## Modules
1. **Location Directory:** custom string hash function, separate chaining, search, add/delete, bucket display, collision count, load factor.
2. **City Map:** adjacency list and adjacency matrix, add/remove two-way road, location/road counts, busiest junction.
3. **Network Check:** BFS, DFS, connected components, minimum number of roads using BFS.
4. **Fibre Network Planner:** Kruskal with Disjoint Set / Union-Find and Prim with a custom Min-Heap. Both compute a minimum spanning tree when the graph is connected.
5. **Emergency Dispatch:** Dijkstra shortest route from the nearest reachable hospital; road closure and distance difference.
6. **Fire Station Planner:** Floyd-Warshall all-pairs shortest distances, path reconstruction, minimax farthest-distance recommendation.

## Algorithm time complexities
Let V be the number of locations and E the number of roads.

| Algorithm / operation | Time complexity |
|---|---:|
| Custom hash lookup / insert / delete | O(1) average, O(V) worst case |
| Display hash table | O(B + V), B = bucket count |
| Adjacency list display | O(V + E) |
| Adjacency matrix display | O(V²) |
| BFS / DFS | O(V + E) |
| Connected components | O(V + E) |
| Fewest roads (BFS) | O(V + E) |
| Kruskal (bubble sort + simple Union-Find) | O(E² + EV) |
| Prim with custom Min-Heap and matrix scan | O(V² + E log E) |
| Dijkstra (matrix-based implementation) | O(V²) per source |
| Floyd-Warshall | O(V³) |
| Floyd-Warshall path lookup | O(V) |

## Screenshots for submission
Run each module and add your own screenshots below. These must be captured from your actual Eclipse console run.

- `screenshots/module1-hashing.png`
- `screenshots/module2-city-map.png`
- `screenshots/module3-bfs-dfs.png`
- `screenshots/module4-mst.png`
- `screenshots/module5-dijkstra.png`
- `screenshots/module6-floyd-warshall.png`

## GitHub submission
Create a **public** GitHub repository named `SmartCityNetworkPlanner`, upload this project including `src/`, `data/city.txt`, and `README.md`, and do **not** upload `bin/`. Submit the repository URL on the LMS.
