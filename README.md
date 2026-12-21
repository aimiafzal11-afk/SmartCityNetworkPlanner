# Smart City Network Planner

**Course:** Data Structures Lab 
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

## Output of each Module
1. **Location Directory:**
<img width="900" height="2626" alt="image" src="https://github.com/user-attachments/assets/d7089719-b3b4-4821-9b23-3c41c92653b1" />
2. **City Map:**
<img width="2368" height="2851" alt="image" src="https://github.com/user-attachments/assets/2af97379-f4cc-499f-848f-b9789b6b7a92" />
3. **Network Check:**
<img width="1360" height="2601" alt="image" src="https://github.com/user-attachments/assets/49805343-81c1-430d-8ff5-cbe6a0517663" />
4. **Fibre Network Planner:**
<img width="900" height="3126" alt="image" src="https://github.com/user-attachments/assets/f7c38571-d20b-40fa-ad77-fef8ba3ec542" />
5. **Emergency Dispatch:**
<img width="900" height="2851" alt="image" src="https://github.com/user-attachments/assets/8472aaaf-1672-4dff-a239-5f39deff0949" />
6. **Fire Station Planner:**
<img width="2216" height="2576" alt="image" src="https://github.com/user-attachments/assets/b4f6c88b-96ef-4785-bc6f-857918abb742" />
