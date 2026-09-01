import java.util.*;

public class BFS {
    public static void main(String[] args) {
        int vertices=11;
        Map<Character, List<Character>> graph  = new LinkedHashMap<>(vertices);
        graph.put('A', Arrays.asList('B','C'));
        graph.put('B', Arrays.asList('D','E'));
        graph.put('C', Arrays.asList('F','G'));
        graph.put('F', Collections.emptyList());
        graph.put('D', Arrays.asList('H'));
        graph.put('H', Collections.emptyList());
        graph.put('E', Arrays.asList('I','J'));
        graph.put('J', Collections.emptyList());
        graph.put('I', Arrays.asList('L'));
        graph.put('L', Collections.emptyList());
        graph.put('G', Arrays.asList('K'));
        graph.put('K', Collections.emptyList());
        bfs('A',graph);
    }
    private static void bfs(char start, Map<Character, List<Character>> graph) {
        Deque<Character> queue = new ArrayDeque<>();
        Set<Character> visited = new HashSet<>();
        List<Character> traversal = new ArrayList<>();

        queue.offer(start);
        visited.add(start);
        while(!queue.isEmpty())
        {
            char node = queue.poll();
            traversal.add(node);
            System.out.println("Dequeued node:" + node + " | queue: " +queue);
            List<Character> neighbors = graph.getOrDefault(node,new ArrayList<>());
            for(int i=0;i<neighbors.size();i++) {
                char next = neighbors.get(i);
                if (!visited.contains(next)) {
                    queue.offer(next);
                    visited.add(next);
                    System.out.println("Enqueued node:" +next+ " | queue: " +queue);
                }
            }
        }
        System.out.println("traversal order -> " +traversal);
    }
}