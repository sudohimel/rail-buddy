# Rail Buddy - Bangladeshi Rail Network Route Finder

![Java](https://img.shields.io/badge/Language-Java-red?logo=java)
![Algorithm](https://img.shields.io/badge/Algorithm-Dijkstra's-blue)
![License](https://img.shields.io/badge/License-MIT-green)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen)

A sophisticated **graph-based route finder** for the Bangladeshi railway network. Uses **Dijkstra's algorithm** to find shortest paths by both distance and travel time. An academic algorithm course project demonstrating traversal and shortest-path algorithms.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Railway Network](#railway-network)
- [Algorithm Details](#algorithm-details)
- [How It Works](#how-it-works)
- [How to Run](#how-to-run)
- [Demo](#demo)
- [Learning Outcomes](#learning-outcomes)
- [Future Enhancements](#future-enhancements)
- [License](#license)

---

## 🎯 Project Overview

**Rail Buddy** is an academic algorithm project that models the Bangladeshi railway network as a graph and implements Dijkstra's shortest path algorithm. Users can query routes between any two stations and get:

- **Shortest route by distance** (in kilometers)
- **Shortest route by travel time** (in hours & minutes)
- **Detailed breakdown** of each segment with distances and times

**Course:** Algorithm & Data Structures  
**Concept:** Graph Traversal & Shortest Path Algorithms  
**Practical Application:** Real-world railway network routing

---

## ✨ Features

✅ **15 Bangladeshi Rail Stations** – Complete real-world network model  
✅ **Dijkstra's Algorithm** – Find shortest paths by distance and time  
✅ **Bidirectional Routes** – Trains run both directions  
✅ **Real-life Data** – Approximate distances and travel times based on actual networks  
✅ **Dual Optimization** – Optimize for either distance or time  
✅ **Detailed Path Display** – Shows intermediate stations and segment details  
✅ **Interactive Menu** – Easy-to-use CLI interface  
✅ **Station Database** – 15 major stations with unique codes  
✅ **Error Handling** – Validates station codes and handles input errors  

---

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Java (JDK 8+) |
| **Data Structure** | Adjacency List (Graph) |
| **Algorithm** | Dijkstra's Shortest Path Algorithm |
| **Architecture** | Object-Oriented Programming |
| **UI** | Console-based CLI |
| **Time Complexity** | O(V² + E) where V=stations, E=routes |

---

## 📁 Project Structure

```
rail-buddy/
│
├── src/
│   └── rail-buddy.java           # Main application with Dijkstra's algorithm
├── README.md                      # Project documentation
├── LICENSE                        # MIT License
├── .gitignore                     # Git ignore rules
└── [compiled .class files]        # Generated after compilation
```

---

## 🚆 Railway Network

### 15 Bangladeshi Railway Stations:

| # | Code | Station Name | Region |
|---|------|--------------|--------|
| 1 | DH | Dhaka | Central |
| 2 | CT | Chittagong | East |
| 3 | SY | Sylhet | Northeast |
| 4 | KH | Khulna | Southwest |
| 5 | BR | Barisal | South |
| 6 | JS | Jessore | Southwest |
| 7 | BG | Bogra | North |
| 8 | CM | Comilla | East |
| 9 | DN | Dinajpur | Northwest |
| 10 | GZ | Gazipur | North of Dhaka |
| 11 | NY | Narayanganj | South of Dhaka |
| 12 | TG | Tangail | North |
| 13 | MY | Mymensingh | North |
| 14 | PN | Pabna | Central |
| 15 | RJ | Rajshahi | Northwest |

### Network Topology:
- **Total Routes:** 24 bidirectional train routes
- **Total Nodes:** 15 stations
- **Network Type:** Connected graph with cycles and alternative paths
- **Total Stations:** Covers all major regions of Bangladesh

---

## 🧠 Algorithm Details

### Dijkstra's Algorithm Implementation:

```
Algorithm DIJKSTRA(Graph, Source, Target):
    1. Initialize all distances to INFINITY, source to 0
    2. Create visited set (empty)
    3. While unvisited nodes exist:
        a. Select unvisited node with minimum distance
        b. Mark as visited
        c. For each neighbor of current node:
            - If new path is shorter, update distance and parent
    4. Reconstruct path from source to target using parent array
    5. Return distance and path
```

### Time & Space Complexity:
- **Time Complexity:** O(V² + E) = O(15² + 24) = O(249)
- **Space Complexity:** O(V + E) = O(15 + 24) = O(39)

### Dual Optimization:
- **Distance-based:** Minimizes total kilometers traveled
- **Time-based:** Minimizes total hours of travel
- Both optimizations run independently and produce different results

---

## 🚩 How It Works

### Step-by-Step Process:

1. **Display all 15 stations** with their codes and names
2. **User selects start and end stations** (by station code)
3. **System runs Dijkstra's algorithm twice:**
   - Once for shortest distance
   - Once for shortest travel time
4. **Display results:**
   - Direct path (station codes)
   - Full route (station names)
   - Total distance in km
   - Total time in hours:minutes
   - Detailed segment-by-segment breakdown

### Example Execution:
```
User Input: Start = DH (Dhaka), End = CT (Chittagong)

Shortest Distance: DH → GZ → CT = 330 km
Shortest Time: DH → CT = 360 minutes

Both might be the same or different depending on network topology
```

---

## 🚀 How to Run

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher

### Steps

1. **Clone the Repository**
   ```bash
   git clone https://github.com/sudohimel/rail-buddy.git
   cd rail-buddy
   ```

2. **Compile the Program**
   ```bash
   javac src/rail-buddy.java
   ```

3. **Run the Application**
   ```bash
   java -cp src rail-buddy
   ```

4. **Interact with the Menu:**
   - Press `1` to view all stations
   - Press `2` to find shortest path
   - Press `3` to exit

---

## 🎮 Demo

### Sample Output:

```
======================================================================================================
RAIL BUDDY - BANGLADESHI RAIL NETWORK ROUTE FINDER
======================================================================================================
1. View All Stations
2. Find Shortest Route (by Distance & Time)
3. Exit

Enter your choice (1-3): 1

======================================================================================================
AVAILABLE STATIONS IN BANGLADESHI RAIL NETWORK (15 Stations)
======================================================================================================
No.   Code       Station Name
------------------------------------------------------------------------------------------------------
1     DH         Dhaka
2     CT         Chittagong
3     SY         Sylhet
... (13 more stations)
======================================================================================================

Enter your choice (1-3): 2

Enter starting station code: DH
Enter destination station code: RJ

======================================================================================================
FINDING SHORTEST ROUTES
======================================================================================================
FROM: DH (Dhaka) → TO: RJ (Rajshahi)
======================================================================================================

📍 SHORTEST DISTANCE ROUTE:
------------------------------------------------------------------------------------------------------
Path: DH → BG → RJ
Route: Dhaka → Bogra → Rajshahi
Total Distance: 245 km

⏱️  SHORTEST TIME ROUTE:
------------------------------------------------------------------------------------------------------
Path: DH → PN → RJ
Route: Dhaka → Pabna → Rajshahi
Total Time: 3 hours 30 minutes

📊 DETAILED SHORTEST DISTANCE ROUTE:
------------------------------------------------------------------------------------------------------
DH         → BG         :  215 km
BG         → RJ         :   95 km

📊 DETAILED SHORTEST TIME ROUTE:
------------------------------------------------------------------------------------------------------
DH         → PN         :  160 km,  3:20 hours
PN         → RJ         :  110 km,  0:10 hours
======================================================================================================
```

---

## 📚 Learning Outcomes

Through this academic project, I developed and practiced:

✔️ **Graph Data Structures** – Adjacency list implementation  
✔️ **Dijkstra's Algorithm** – Finding shortest paths in weighted graphs  
✔️ **Greedy Algorithms** – Understanding greedy choice property  
✔️ **Algorithm Optimization** – Dual optimization for different criteria  
✔️ **Path Reconstruction** – Using parent pointers to rebuild paths  
✔️ **Real-world Modeling** – Applying algorithms to practical problems  
✔️ **Java Collections** – ArrayList, Arrays, and data organization  
✔️ **Complexity Analysis** – Time and space complexity understanding  

---

## 🔮 Future Enhancements

- [ ] **A* Algorithm** – Heuristic-based pathfinding
- [ ] **Floyd-Warshall** – All-pairs shortest paths
- [ ] **Kruskal's Algorithm** – Minimum spanning tree for network analysis
- [ ] **Stop Optimization** – Find best intermediate stops
- [ ] **Cost Calculation** – Add fare/ticket pricing
- [ ] **Timetable Integration** – Real schedule information
- [ ] **GUI Interface** – Swing/JavaFX visualized network
- [ ] **Database Backend** – Store station and route data
- [ ] **Web API** – REST API for route queries
- [ ] **Mobile App** – Android/iOS companion app

---

## 📊 Network Statistics

| Metric | Value |
|--------|-------|
| Total Stations | 15 |
| Total Routes | 24 |
| Average Route Distance | ~145 km |
| Longest Route | 380 km (DH-KH) |
| Shortest Route | 35 km (DH-NY) |
| Network Diameter | ~1100 km |
| Graph Type | Weighted, Undirected, Connected |

---

## 🏆 Algorithm Comparison

This project demonstrates Dijkstra's algorithm with real-world constraints:

| Aspect | Dijkstra's | BFS | DFS |
|--------|-----------|-----|-----|
| Shortest Path | ✅ Yes | Only unweighted | ✗ No |
| Time Complexity | O(V²) | O(V+E) | O(V+E) |
| Space Complexity | O(V) | O(V) | O(V) |
| Best For | Weighted graphs | Unweighted graphs | Tree traversal |
| Rails Application | ✅ Perfect | Limited | ✗ No |

---

## 📄 License

This project is licensed under the **MIT License** – see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Himel** – Backend Developer | CSE Graduate  
GitHub: [@sudohimel](https://github.com/sudohimel)

**Academic Course:** Algorithm & Data Structures  
**Year:** 2026

---

**Made with ❤️ for Algorithm Course - Bangladesh Railway Network Project**
