import java.util.*;

class Station {
    String code;
    String name;
    int id;

    Station(int id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %s", code, name);
    }
}

class Edge {
    int destination;
    int distance;  // in km
    int time;      // in minutes

    Edge(int destination, int distance, int time) {
        this.destination = destination;
        this.distance = distance;
        this.time = time;
    }
}

class RailBuddy {
    private Station[] stations;
    private List<Edge>[] graph;
    private Scanner scanner;
    private static final int STATION_COUNT = 15;

    @SuppressWarnings("unchecked")
    RailBuddy() {
        stations = new Station[STATION_COUNT];
        graph = new ArrayList[STATION_COUNT];
        scanner = new Scanner(System.in);
        
        for (int i = 0; i < STATION_COUNT; i++) {
            graph[i] = new ArrayList<>();
        }
        
        initializeStations();
        buildRailNetwork();
    }

    private void initializeStations() {
        stations[0] = new Station(0, "DH", "Dhaka");
        stations[1] = new Station(1, "CT", "Chittagong");
        stations[2] = new Station(2, "SY", "Sylhet");
        stations[3] = new Station(3, "KH", "Khulna");
        stations[4] = new Station(4, "BR", "Barisal");
        stations[5] = new Station(5, "JS", "Jessore");
        stations[6] = new Station(6, "BG", "Bogra");
        stations[7] = new Station(7, "CM", "Comilla");
        stations[8] = new Station(8, "DN", "Dinajpur");
        stations[9] = new Station(9, "GZ", "Gazipur");
        stations[10] = new Station(10, "NY", "Narayanganj");
        stations[11] = new Station(11, "TG", "Tangail");
        stations[12] = new Station(12, "MY", "Mymensingh");
        stations[13] = new Station(13, "PN", "Pabna");
        stations[14] = new Station(14, "RJ", "Rajshahi");
    }

    private void buildRailNetwork() {
        // Add bidirectional edges (distance in km, time in minutes)
        // Dhaka (0) connections
        addConnection(0, 1, 280, 360);   // Dhaka - Chittagong
        addConnection(0, 2, 240, 300);   // Dhaka - Sylhet
        addConnection(0, 3, 380, 480);   // Dhaka - Khulna
        addConnection(0, 9, 50, 45);     // Dhaka - Gazipur
        addConnection(0, 10, 35, 40);    // Dhaka - Narayanganj
        addConnection(0, 11, 90, 120);   // Dhaka - Tangail
        addConnection(0, 12, 120, 150);  // Dhaka - Mymensingh
        addConnection(0, 13, 160, 200);  // Dhaka - Pabna

        // Chittagong (1) connections
        addConnection(1, 7, 95, 120);    // Chittagong - Comilla
        addConnection(1, 4, 260, 320);   // Chittagong - Barisal

        // Sylhet (2) connections
        addConnection(2, 12, 230, 280);  // Sylhet - Mymensingh

        // Khulna (3) connections
        addConnection(3, 5, 95, 120);    // Khulna - Jessore
        addConnection(3, 4, 180, 220);   // Khulna - Barisal
        addConnection(3, 14, 220, 260);  // Khulna - Rajshahi

        // Barisal (4) connections
        addConnection(4, 10, 320, 400);  // Barisal - Narayanganj

        // Jessore (5) connections
        addConnection(5, 6, 180, 220);   // Jessore - Bogra

        // Bogra (6) connections
        addConnection(6, 8, 150, 180);   // Bogra - Dinajpur
        addConnection(6, 14, 95, 120);   // Bogra - Rajshahi

        // Comilla (7) connections
        addConnection(7, 11, 200, 250);  // Comilla - Tangail

        // Dinajpur (8) connections
        addConnection(8, 14, 280, 340);  // Dinajpur - Rajshahi

        // Gazipur (9) connections
        addConnection(9, 10, 65, 60);    // Gazipur - Narayanganj

        // Narayanganj (10) connections
        addConnection(10, 11, 90, 110);  // Narayanganj - Tangail

        // Tangail (11) connections
        addConnection(11, 12, 50, 60);   // Tangail - Mymensingh
        addConnection(11, 13, 85, 100);  // Tangail - Pabna

        // Mymensingh (12) connections
        addConnection(12, 6, 210, 260);  // Mymensingh - Bogra

        // Pabna (13) connections
        addConnection(13, 14, 110, 130); // Pabna - Rajshahi
    }

    private void addConnection(int src, int dest, int distance, int time) {
        graph[src].add(new Edge(dest, distance, time));
        graph[dest].add(new Edge(src, distance, time));
    }

    public void displayAllStations() {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("AVAILABLE STATIONS IN BANGLADESHI RAIL NETWORK (15 Stations)");
        System.out.println("=".repeat(100));
        System.out.printf("%-5s %-10s %s\n", "No.", "Code", "Station Name");
        System.out.println("-".repeat(100));
        
        for (int i = 0; i < STATION_COUNT; i++) {
            System.out.printf("%-5d %s\n", i + 1, stations[i]);
        }
        System.out.println("=".repeat(100));
    }

    public int getStationByCode() {
        System.out.print("Enter station code: ");
        String code = scanner.nextLine().toUpperCase();
        
        for (int i = 0; i < STATION_COUNT; i++) {
            if (stations[i].code.equals(code)) {
                return i;
            }
        }
        System.out.println("Invalid station code!");
        return -1;
    }

    public ShortestPathResult dijkstraDistance(int start) {
        int[] distance = new int[STATION_COUNT];
        int[] parent = new int[STATION_COUNT];
        boolean[] visited = new boolean[STATION_COUNT];
        
        for (int i = 0; i < STATION_COUNT; i++) {
            distance[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        
        distance[start] = 0;
        
        for (int i = 0; i < STATION_COUNT - 1; i++) {
            int u = -1;
            int minDist = Integer.MAX_VALUE;
            
            for (int v = 0; v < STATION_COUNT; v++) {
                if (!visited[v] && distance[v] < minDist) {
                    minDist = distance[v];
                    u = v;
                }
            }
            
            if (u == -1) break;
            visited[u] = true;
            
            for (Edge edge : graph[u]) {
                int v = edge.destination;
                if (!visited[v] && distance[u] + edge.distance < distance[v]) {
                    distance[v] = distance[u] + edge.distance;
                    parent[v] = u;
                }
            }
        }
        
        return new ShortestPathResult(distance, parent);
    }

    public ShortestPathResult dijkstraTime(int start) {
        int[] time = new int[STATION_COUNT];
        int[] parent = new int[STATION_COUNT];
        boolean[] visited = new boolean[STATION_COUNT];
        
        for (int i = 0; i < STATION_COUNT; i++) {
            time[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        
        time[start] = 0;
        
        for (int i = 0; i < STATION_COUNT - 1; i++) {
            int u = -1;
            int minTime = Integer.MAX_VALUE;
            
            for (int v = 0; v < STATION_COUNT; v++) {
                if (!visited[v] && time[v] < minTime) {
                    minTime = time[v];
                    u = v;
                }
            }
            
            if (u == -1) break;
            visited[u] = true;
            
            for (Edge edge : graph[u]) {
                int v = edge.destination;
                if (!visited[v] && time[u] + edge.time < time[v]) {
                    time[v] = time[u] + edge.time;
                    parent[v] = u;
                }
            }
        }
        
        return new ShortestPathResult(time, parent);
    }

    private List<Integer> getPath(int[] parent, int destination) {
        List<Integer> path = new ArrayList<>();
        int current = destination;
        
        while (current != -1) {
            path.add(0, current);
            current = parent[current];
        }
        
        return path;
    }

    public void findAndDisplayShortestPaths(int start, int end) {
        if (start == -1 || end == -1 || start == end) {
            System.out.println("Invalid station selection!");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.println("FINDING SHORTEST ROUTES");
        System.out.println("=".repeat(100));
        System.out.printf("FROM: %s (%s) → TO: %s (%s)\n", 
            stations[start].code, stations[start].name,
            stations[end].code, stations[end].name);
        System.out.println("=".repeat(100));

        // Find shortest distance
        ShortestPathResult distResult = dijkstraDistance(start);
        List<Integer> distPath = getPath(distResult.parent, end);
        int totalDist = distResult.distance[end];

        // Find shortest time
        ShortestPathResult timeResult = dijkstraTime(start);
        List<Integer> timePath = getPath(timeResult.parent, end);
        int totalTime = timeResult.time[end];

        // Display shortest distance route
        System.out.println("\n📍 SHORTEST DISTANCE ROUTE:");
        System.out.println("-".repeat(100));
        System.out.print("Path: ");
        for (int i = 0; i < distPath.size(); i++) {
            int station = distPath.get(i);
            System.out.print(stations[station].code);
            if (i < distPath.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        
        System.out.print("Route: ");
        for (int i = 0; i < distPath.size(); i++) {
            int station = distPath.get(i);
            System.out.print(stations[station].name);
            if (i < distPath.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        
        if (totalDist == Integer.MAX_VALUE) {
            System.out.println("Total Distance: No route available");
        } else {
            System.out.printf("Total Distance: %d km\n", totalDist);
        }

        // Display shortest time route
        System.out.println("\n⏱️  SHORTEST TIME ROUTE:");
        System.out.println("-".repeat(100));
        System.out.print("Path: ");
        for (int i = 0; i < timePath.size(); i++) {
            int station = timePath.get(i);
            System.out.print(stations[station].code);
            if (i < timePath.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        
        System.out.print("Route: ");
        for (int i = 0; i < timePath.size(); i++) {
            int station = timePath.get(i);
            System.out.print(stations[station].name);
            if (i < timePath.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        
        if (totalTime == Integer.MAX_VALUE) {
            System.out.println("Total Time: No route available");
        } else {
            int hours = totalTime / 60;
            int minutes = totalTime % 60;
            System.out.printf("Total Time: %d hours %d minutes\n", hours, minutes);
        }

        // Show intermediate distances and times
        System.out.println("\n📊 DETAILED SHORTEST DISTANCE ROUTE:");
        System.out.println("-".repeat(100));
        for (int i = 0; i < distPath.size() - 1; i++) {
            int from = distPath.get(i);
            int to = distPath.get(i + 1);
            int segmentDist = getEdgeDistance(from, to);
            System.out.printf("%-10s → %-10s : %4d km\n", 
                stations[from].code, stations[to].code, segmentDist);
        }

        System.out.println("\n📊 DETAILED SHORTEST TIME ROUTE:");
        System.out.println("-".repeat(100));
        for (int i = 0; i < timePath.size() - 1; i++) {
            int from = timePath.get(i);
            int to = timePath.get(i + 1);
            int segmentTime = getEdgeTime(from, to);
            int segmentDist = getEdgeDistance(from, to);
            int hours = segmentTime / 60;
            int minutes = segmentTime % 60;
            System.out.printf("%-10s → %-10s : %3d km, %2d:%02d hours\n", 
                stations[from].code, stations[to].code, segmentDist, hours, minutes);
        }

        System.out.println("=".repeat(100));
    }

    private int getEdgeDistance(int from, int to) {
        for (Edge edge : graph[from]) {
            if (edge.destination == to) {
                return edge.distance;
            }
        }
        return 0;
    }

    private int getEdgeTime(int from, int to) {
        for (Edge edge : graph[from]) {
            if (edge.destination == to) {
                return edge.time;
            }
        }
        return 0;
    }

    public void run() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "=".repeat(100));
            System.out.println("RAIL BUDDY - BANGLADESHI RAIL NETWORK ROUTE FINDER");
            System.out.println("=".repeat(100));
            System.out.println("1. View All Stations");
            System.out.println("2. Find Shortest Route (by Distance & Time)");
            System.out.println("3. Exit");
            System.out.print("\nEnter your choice (1-3): ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1:
                        displayAllStations();
                        break;
                    case 2:
                        displayAllStations();
                        System.out.print("\nEnter starting station code: ");
                        String startCode = scanner.nextLine().toUpperCase();
                        int start = -1;
                        for (int i = 0; i < STATION_COUNT; i++) {
                            if (stations[i].code.equals(startCode)) {
                                start = i;
                                break;
                            }
                        }
                        
                        System.out.print("Enter destination station code: ");
                        String endCode = scanner.nextLine().toUpperCase();
                        int end = -1;
                        for (int i = 0; i < STATION_COUNT; i++) {
                            if (stations[i].code.equals(endCode)) {
                                end = i;
                                break;
                            }
                        }
                        
                        if (start != -1 && end != -1) {
                            findAndDisplayShortestPaths(start, end);
                        } else {
                            System.out.println("Invalid station code!");
                        }
                        break;
                    case 3:
                        System.out.println("\nThank you for using Rail Buddy! Safe travels! 🚆");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please select 1, 2, or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        RailBuddy app = new RailBuddy();
        app.run();
    }
}

class ShortestPathResult {
    int[] distance;
    int[] parent;

    ShortestPathResult(int[] distance, int[] parent) {
        this.distance = distance;
        this.parent = parent;
    }
}
