import java.util.*;

class DFS {


    public static void main(String[] args){
       int vertices = 11;
       Map<Character,List<Character>> graph = new HashMap<>(vertices);

            graph.put('A', Arrays.asList('B','C'));
            graph.put('B',Arrays.asList('D','E'));
            graph.put('D',Arrays.asList('H'));
            graph.put('C',Arrays.asList('F','G'));
            graph.put('H',Collections.emptyList());
            graph.put('E',Arrays.asList('I','J'));
            graph.put('I',Arrays.asList('L'));
            graph.put('J',Collections.emptyList());
            graph.put('G',Arrays.asList('K'));
            graph.put('F',Collections.emptyList());
            graph.put('K',Collections.emptyList());
            dfs('A',graph);

    }

     static void dfs(char start, Map<Character, List<Character>> graph) {
        Deque<Character> stack = new ArrayDeque<>();
        Set<Character> visited = new HashSet<>();
        List<Character> traversal = new ArrayList<>();

        stack.push(start);
        visited.add(start);
        while(!stack.isEmpty()) {
            char node = stack.pop();
            traversal.add(node);
            System.out.println("popped node: " +node+ " | stack: " +stack);

            List<Character> neighbours = graph.getOrDefault(node, new ArrayList<>());
            for (int i = neighbours.size()-1; i >= 0; i--) {
                char next = neighbours.get(i);
                if (!visited.contains(next)) {
                    visited.add(next);
                    stack.push(next);
                    System.out.println("pushed node:" + next + " | stack: " +stack);
                }
            }
        }
             System.out.println(traversal);

    }

}
