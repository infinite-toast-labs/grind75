# Grind 75 - LeetCode Practice (Java)

75 LeetCode problems organized as a Maven project for IntelliJ IDEA.

## Setup

Open `pom.xml` in IntelliJ as a Maven project. Requires Java 17+.

## Project Structure

```
src/main/java/grind75/
  common/             ListNode, TreeNode, Node (shared data structures)
  problems/
    easy/             24 problems (#1-#24)
    medium/           42 problems (#25-#66)
    hard/              9 problems (#67-#75)

src/test/java/grind75/problems/
    easy/             24 test classes
    medium/           42 test classes
    hard/              9 test classes
```

## Workflow

1. Open a problem class (e.g. `TwoSum.java`) and read the problem in the Javadoc
2. Implement your solution in the method body (replace the `throw`)
3. Click the **Run** button next to `main()` for a quick smoke test
4. Right-click the test class (e.g. `TwoSumTest.java`) to run all test cases

## Filtering by Category with @Tag

Every test class is annotated with JUnit 5 `@Tag` annotations matching its problem categories. This lets you run all problems of a specific category directly from IntelliJ.

### How to filter

1. **Run > Edit Configurations...** (or click the dropdown next to the Run button)
2. Click **+** > **JUnit**
3. Set **Test kind** to **Tags**
4. Enter a tag name (e.g. `Array`)
5. Click **OK** and run

This will execute all tests tagged with that category across easy, medium, and hard.

### Available tags

| Tag | Description |
|-----|-------------|
| `Array` | Array manipulation problems |
| `Backtracking` | Backtracking / exhaustive search |
| `BFS` | Breadth-first search |
| `BinarySearch` | Binary search |
| `BitManipulation` | Bit manipulation |
| `BST` | Binary search tree specific |
| `Design` | Data structure design |
| `DFS` | Depth-first search |
| `DivideAndConquer` | Divide and conquer |
| `DynamicProgramming` | Dynamic programming |
| `Graph` | Graph problems |
| `Greedy` | Greedy algorithms |
| `HashTable` | Hash map / hash set |
| `Heap` | Priority queue / heap |
| `LinkedList` | Linked list |
| `Math` | Math / number theory |
| `Matrix` | 2D grid / matrix |
| `MergeSort` | Merge sort |
| `MonotonicStack` | Monotonic stack |
| `PrefixSum` | Prefix sum |
| `Queue` | Queue |
| `Recursion` | Recursion |
| `Simulation` | Simulation |
| `SlidingWindow` | Sliding window |
| `Sorting` | Sorting |
| `Stack` | Stack |
| `String` | String manipulation |
| `TopologicalSort` | Topological sort |
| `Tree` | Binary tree |
| `Trie` | Trie / prefix tree |
| `TwoPointers` | Two pointers |
| `UnionFind` | Union-Find / disjoint set |

### Combining tags

IntelliJ's JUnit tag expression supports `|` (or), `&` (and), and `!` (not):

- `Array | String` -- run all Array or String problems
- `Tree & DFS` -- run only problems tagged with both Tree and DFS
- `!Design` -- run everything except Design problems
- `DynamicProgramming & !Array` -- DP problems that aren't Array-based
