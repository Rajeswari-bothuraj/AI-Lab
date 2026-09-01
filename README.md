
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

