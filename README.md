Lab 2 — DFS: Becoming the Intelligent Agent
1. Objective

To implement and understand Depth First Search (DFS) by simulating an intelligent robot navigating through a state-space graph.

The robot:

Starts at node A.
Always chooses the leftmost unexplored path.
Continues exploring until no new node can be reached.
Backtracks when necessary.
Never visits an already visited node.
Stops after all reachable nodes have been explored.


Recursive function:
Recursion uses the JVM's call stack implicitly, 
so it's more elegant but risks StackOverflowError on very deep graphs. Iterative DFS uses an explicit stack, 
giving full control and visibility — which is why it's the standard choice when you need to trace or print the stack state, 
as required in this lab.

private static void dfs(char node, Map<Character, List<Character>> graph,
Set<Character> visited, List<Character> traversal) {
visited.add(node);
traversal.add(node);
System.out.println("visiting: " + node);

        for (char neighbor : graph.getOrDefault(node, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, graph, visited, traversal);
            }
        }
    }
}

Iteration table:

| Iteration | Current Node | Stack             | Visited                                | Action             |
| --------: | :----------: | :---------------- | :------------------------------------- | :----------------- |
|         1 |     **A**    | `[A]`             | `{A}`                                  | Forward            |
|         2 |     **B**    | `[A, B]`          | `{A, B}`                               | Forward            |
|         3 |     **D**    | `[A, B, D]`       | `{A, B, D}`                            | Forward            |
|         4 |     **H**    | `[A, B, D, H]`    | `{A, B, D, H}`                         | Forward            |
|         5 |     **D**    | `[A, B, D]`       | `{A, B, D, H}`                         | Backtrack          |
|         6 |     **B**    | `[A, B]`          | `{A, B, D, H}`                         | Backtrack          |
|         7 |     **E**    | `[A, B, E]`       | `{A, B, D, E, H}`                      | Forward            |
|         8 |     **I**    | `[A, B, E, I]`    | `{A, B, D, E, H, I}`                   | Forward            |
|         9 |     **L**    | `[A, B, E, I, L]` | `{A, B, D, E, H, I, L}`                | Forward            |
|        10 |     **I**    | `[A, B, E, I]`    | `{A, B, D, E, H, I, L}`                | Backtrack          |
|        11 |     **E**    | `[A, B, E]`       | `{A, B, D, E, H, I, L}`                | Backtrack          |
|        12 |     **J**    | `[A, B, E, J]`    | `{A, B, D, E, H, I, J, L}`             | Forward            |
|        13 |     **E**    | `[A, B, E]`       | `{A, B, D, E, H, I, J, L}`             | Backtrack          |
|        14 |     **B**    | `[A, B]`          | `{A, B, D, E, H, I, J, L}`             | Backtrack          |
|        15 |     **C**    | `[A, C]`          | `{A, B, C, D, E, H, I, J, L}`          | Forward            |
|        16 |     **F**    | `[A, C, F]`       | `{A, B, C, D, E, F, H, I, J, L}`       | Forward            |
|        17 |     **C**    | `[A, C]`          | `{A, B, C, D, E, F, H, I, J, L}`       | Backtrack          |
|        18 |     **G**    | `[A, C, G]`       | `{A, B, C, D, E, F, G, H, I, J, L}`    | Forward            |
|        19 |     **K**    | `[A, C, G, K]`    | `{A, B, C, D, E, F, G, H, I, J, K, L}` | Forward            |
|        20 |     **G**    | `[A, C, G]`       | `{A, B, C, D, E, F, G, H, I, J, K, L}` | Backtrack          |
|        21 |     **C**    | `[A, C]`          | `{A, B, C, D, E, F, G, H, I, J, K, L}` | Backtrack          |
|        22 |     **A**    | `[A]`             | `{A, B, C, D, E, F, G, H, I, J, K, L}` | Backtrack → Finish |


Output:
/usr/lib/jvm/java-21-openjdk-amd64/bin/java -javaagent:/home/aadithconsulting/idea-IU-262.8665.337/lib/idea_rt.jar=43289 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath /home/aadithconsulting/Javaprograms/DFS/out/production/DFS DFS
popped node: A | stack: []
pushed node:C | stack: [C]
pushed node:B | stack: [B, C]
popped node: B | stack: [C]
pushed node:E | stack: [E, C]
pushed node:D | stack: [D, E, C]
popped node: D | stack: [E, C]
pushed node:H | stack: [H, E, C]
popped node: H | stack: [E, C]
popped node: E | stack: [C]
pushed node:J | stack: [J, C]
pushed node:I | stack: [I, J, C]
popped node: I | stack: [J, C]
pushed node:L | stack: [L, J, C]
popped node: L | stack: [J, C]
popped node: J | stack: [C]
popped node: C | stack: []
pushed node:G | stack: [G]
pushed node:F | stack: [F, G]
popped node: F | stack: [G]
popped node: G | stack: []
pushed node:K | stack: [K]
popped node: K | stack: []
[A, B, D, H, E, I, L, J, C, F, G, K]

Process finished with exit code 0

Final Traversal Order:
[A, B, D, H, E, I, L, J, C, F, G, K]


Timecomplexity:
Iterative: O(V+E) 
Recursive: O(V+E) 

Space complexity: (visited set)-Iterative-O(V) 
Space complexity:(stack)
Iterative:O(V) worst case	
Recursive:O(H) — height of graph, ≤ V

