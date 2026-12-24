# Project Notes

The 57-page source report contains ten core algorithm studies and a special-problem section comparing brute-force and Held–Karp solutions for TSP. It presents pseudocode, theoretical complexity, repeated execution-time tables, plots, and Java code.

## Experimental interpretation

The recorded nanosecond values depend on the original computer, JVM, input generation, and system load. They should not be treated as universal results. The PDF's extracted tables also contain some formatting ambiguities, so uncertain digits have not been copied into a CSV dataset.

## Implementation clarifications

- Binary Search requires sorted input.
- BFS with adjacency lists runs in O(V + E); on a dense graph this can be O(V²).
- Dijkstra and Prim have different complexity depending on graph representation and priority-queue implementation. The implementations here use adjacency lists and a priority queue.
- Dijkstra does not support negative edge weights.
- Naive recursive Fibonacci and brute-force TSP should only be tested with small inputs.
- Held–Karp uses exponential memory and becomes impractical as the city count grows.

## Recommended benchmarking procedure

1. Generate inputs before starting the timer.
2. Warm up the JVM.
3. Repeat each measurement several times.
4. Record the median or average.
5. Keep hardware, Java version, and test conditions fixed.
6. Exclude console output and input generation from the timed section.
