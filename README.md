# Bonus Task: Edge Removal from an MST

This project implements a solution for dynamically maintaining a Minimum Spanning Tree (MST). It demonstrates how to efficiently find a replacement edge to reconnect the graph after removing an edge from the MST, ensuring the total weight remains minimal.

## Project Goal
As per the task requirements, this program performs the following steps:
1.  **Builds the MST** from a given graph using Kruskal's Algorithm.
2.  **Displays the initial MST** edges and total cost.
3.  **Removes a specific edge** from the MST.
4.  **Identifies the connected components** created by the removal.
5.  **Finds the optimal replacement edge** to reconnect the components.
6.  **Displays the new (recovered) MST**.

## How to Run

The project is written in pure **Java** (JDK 11+) with no external dependencies. You can run it directly from the command line or an IDE.

### Option 1: Run via Command Line (Recommended)


2.  Create an output directory and compile the source code:
    ```bash
    mkdir out
    javac -d out src/main/java/com/mstproject/*.java
    ```

3.  Run the program:
    ```bash
    java -cp out com.mstproject.Main
    ```

### Option 2: Run via IntelliJ IDEA

1.  Open the project folder in **IntelliJ IDEA**.
2.  Navigate to `src/main/java/com/mstproject/Main.java`.
3.  Right-click on the file and select **Run 'Main.main()'**.

## Project Structure

* **`Main.java`**: Contains the main execution logic, graph initialization, and the reconnection algorithm.
* **`Graph.java`**: Represents the graph structure.
* **`Edge.java`**: Represents a weighted edge (implements `Comparable` for sorting).
* **`DSU.java`**: Implements the Disjoint Set Union structure used for Kruskal's algorithm.

## Example Output

When running the program, you will see the following output demonstrating the logic:

```text
--- 1. Initial MST Construction ---
Initial MST:
  (3 <-> 4, w:1)
  (1 <-> 2, w:2)
  (0 <-> 2, w:3)
  (1 <-> 4, w:4)
  (3 <-> 5, w:8)
Total Cost: 18

--- 2. Removing an Edge ---
Removing edge: (1 <-> 4, w:4)

--- 3. Reconnecting Components ---
Component 1: [0, 1, 2]
Component 2: [3, 4, 5]
Replacement edge found: (1 <-> 3, w:5)

--- 4. Final Result ---
Recovered MST:
  (3 <-> 4, w:1)
  (1 <-> 2, w:2)
  (0 <-> 2, w:3)
  (1 <-> 3, w:5)
  (3 <-> 5, w:8)
Total Cost: 19