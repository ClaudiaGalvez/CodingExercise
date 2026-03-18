# CODING EXERCISES
Coding Exercises for TE-MPE-CB-2026-16-GRAE

## Coding Exercise 1
Small Java function that finds duplicated elements in a Stream while keeping the order of their first appearance.

### Example
Input:
["b","a","c","c","e","a","c","d","c","d"]
Output:
["a", "c", "d"]

### How it works
1. Count how many times each element appears using a `HashMap`.
2. Select the elements that appear more than once.
3. Return them as a `Stream`.

### Complexity
Time complexity:  
O(n)
Space complexity:  
O(n)
Where `n` is the number of elements in the input stream.

## Coding Exercise 2

### Memory Constraints Consideration
In the first implementation, the input stream is assumed to fit entirely in memory.
Because of that, the algorithm stores the occurrences of each element in a Map and processes the data in memory.

However, in the second scenario the stream may contain an unbounded number of elements and the environment is memory constrained.
This means we cannot store all unique elements in memory.

To handle this situation, the implementation processes the stream incrementally and stores the occurrences on disk instead of keeping everything in memory.
This allows the algorithm to handle very large or infinite streams while keeping memory usage low.

This approach trades memory efficiency for disk access, which is slower but enables the system to scale beyond available RAM.

## Design Decisions
### Why no packages or Maven?
This project intentionally uses a flat structure. This decision was made because:
- The exercise is small and self-contained
- Adding package structure or build tools would introduce unnecessary complexity
- It allows quick compilation and execution without setup

In a real-world project, I would use:
- Proper package structure (`com.example...`)
- Build tools such as Maven
- Separation between source and test code

## Selection the implementation
Both implementations are included in `Main.java`:
- Stage 1: in-memory solution (`DuplicateFinder`)
- Stage 2: memory-constrained solution (`DuplicateFinderOptimized`)

To run a specific version, simply comment/uncomment the corresponding section in `Main.java`.

## How to Run (bash)
Compile: 
javac *.java

Run:
java Main

## Requirements
- Java 17+
