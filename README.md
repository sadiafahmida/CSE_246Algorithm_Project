# CSE-246 Algorithm Analysis

A Java 17 project organized from the supplied CSE-246 project report. It includes implementations of the 12 algorithms studied in the report, a runnable demonstration, and project notes.

## Included algorithms

1. Linear Search — O(n) time, O(1) auxiliary space
2. Binary Search — O(log n) time, O(1) auxiliary space (sorted input required)
3. Merge Sort — O(n log n) time, O(n) auxiliary space
4. Quick Sort — average O(n log n), worst O(n²)
5. Recursive Fibonacci — O(2ⁿ) time, O(n) call-stack space
6. 0/1 Knapsack (DP) — O(nW) time and space
7. Breadth-First Search — O(V + E)
8. Dijkstra (priority queue) — O((V + E) log V), non-negative weights
9. Prim (priority queue) — O(E log V) for adjacency-list representation
10. Floyd–Warshall — O(V³) time, O(V²) space
11. TSP Brute Force — factorial time
12. TSP Held–Karp — O(n² · 2ⁿ) time, O(n · 2ⁿ) space

## Run

Requirements: Java 17+ and Maven 3.8+.

```bash
mvn clean package
mvn exec:java
```

Without Maven:

```bash
javac -d out src/main/java/Main.java
java -cp out Main
```

## Notes

- This is a cleaned, organized implementation based on the supplied report, not a claim that every original code line has been reproduced verbatim.
- Binary Search receives a sorted array.
- Dijkstra requires non-negative edge weights.
- Naive recursive Fibonacci and brute-force TSP are computationally expensive; use small inputs only.
- The original PDF contains hardware-dependent nanosecond measurements. They are not treated as reproducible benchmark results here. See `docs/PROJECT_NOTES.md`.
- Review the source, run it locally, and update author/course metadata before submission.
