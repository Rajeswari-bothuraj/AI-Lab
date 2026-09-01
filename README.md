
Lab 3  BFS: Becoming the Intelligent Agent 
1.Objective:
To implement and understand Breadth First Search (BFS) by simulating an intelligent robot navigating through the same state-space graph used in the DFS lab.
The robot:
Starts at node A.
Explores all neighbors at the current level before moving to the next level (breadth-wise, not depth-wise).
Uses a queue (FIFO) instead of a stack.
Marks a node visited at enqueue-time, not dequeue-time — this prevents the same node being queued twice via two different parents.
Never visits an already visited node.
Stops when the queue becomes empty (all reachable nodes explored).

2.Graph:
                    A
                    / \
                    B   C
                    /\   /\
                    D  E F  G
                    |  |\    \
                    H  I J    K
                    |
                    L

3.Iteration Table:
Step	Action	Node	Queue (after)	Visited (after)
1	Dequeue    	A	        []	            {A}
2	Enqueue	    B	        [B]	            {A, B}
3	Enqueue 	C	        [B, C]	        {A, B, C}
4	Dequeue 	B	        [C]	            {A, B, C}
5	Enqueue 	D	        [C, D]	        {A, B, C, D}
6	Enqueue 	E	        [C, D, E]	    {A, B, C, D, E}
7	Dequeue	    C	        [D, E]	        {A, B, C, D, E}
8	Enqueue 	F	        [D, E, F]	    {A, B, C, D, E, F}
9	Enqueue 	G       	[D, E, F, G]	{A, B, C, D, E, F, G}
10	Dequeue 	D       	[E, F, G]	    {A, B, C, D, E, F, G}
11	Enqueue 	H       	[E, F, G, H]	{A, B, C, D, E, F, G, H}
12	Dequeue 	E       	[F, G, H]	    {A, B, C, D, E, F, G, H}
13	Enqueue	    I	        [F, G, H, I]	{A, B, C, D, E, F, G, H, I}
14	Enqueue	    J	        [F, G, H, I, J]	{A, B, C, D, E, F, G, H, I, J}
15	Dequeue	    F	        [G, H, I, J]	{A, B, C, D, E, F, G, H, I, J}
16	Dequeue	    G	        [H, I, J]	    {A, B, C, D, E, F, G, H, I, J}
17	Enqueue	    K	        [H, I, J, K]	{A, B, C, D, E, F, G, H, I, J, K}
18	Dequeue 	H	        [I, J, K]	    {A, B, C, D, E, F, G, H, I, J, K}
19	Dequeue	    I	        [J, K]	        {A, B, C, D, E, F, G, H, I, J, K}
20	Enqueue	    L	        [J, K, L]	    {A, B, C, D, E, F, G, H, I, J, K, L}
21	Dequeue	    J       	[K, L]	        {A, B, C, D, E, F, G, H, I, J, K, L}
22	Dequeue	    K	        [L]	            {A, B, C, D, E, F, G, H, I, J, K, L}
23	Dequeue	    L	        []	            {A, B, C, D, E, F, G, H, I, J, K, L} — Finish


Output:
/usr/lib/jvm/java-1.21.0-openjdk-amd64/bin/java -javaagent:/home/aadithconsulting/idea-IU-262.8665.337/lib/idea_rt.jar=35855 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath /home/aadithconsulting/BFS/out/production/BFS BFS
Dequeued node:A | queue: []
Enqueued node:B | queue: [B]
Enqueued node:C | queue: [B, C]
Dequeued node:B | queue: [C]
Enqueued node:D | queue: [C, D]
Enqueued node:E | queue: [C, D, E]
Dequeued node:C | queue: [D, E]
Enqueued node:F | queue: [D, E, F]
Enqueued node:G | queue: [D, E, F, G]
Dequeued node:D | queue: [E, F, G]
Enqueued node:H | queue: [E, F, G, H]
Dequeued node:E | queue: [F, G, H]
Enqueued node:I | queue: [F, G, H, I]
Enqueued node:J | queue: [F, G, H, I, J]
Dequeued node:F | queue: [G, H, I, J]
Dequeued node:G | queue: [H, I, J]
Enqueued node:K | queue: [H, I, J, K]
Dequeued node:H | queue: [I, J, K]
Dequeued node:I | queue: [J, K]
Enqueued node:L | queue: [J, K, L]
Dequeued node:J | queue: [K, L]
Dequeued node:K | queue: [L]
Dequeued node:L | queue: []
[A, B, C, D, E, F, G, H, I, J, K, L]

Process finished with exit code 0

Time complexity: O(V + E)
Space complexity:O(V)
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

