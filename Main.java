public class Main {

    public static void main(String[] args) {

        int n = 5;
        int budget = 1;
        int source = 0;

        GraphSolver solver = new GraphSolver(n);

        solver.addEdge(0, 1, 4);
        solver.addEdge(0, 2, 2);
        solver.addEdge(1, 2, 3);
        solver.addEdge(2, 1, 1);
        solver.addEdge(1, 3, 2);
        solver.addEdge(1, 4, 3);
        solver.addEdge(2, 3, 4);
        solver.addEdge(2, 4, 5);
        solver.addEdge(4, 3, 1);

        double[] distances;

        if (budget == -1) {
            distances = solver.dijkstra(source);
        } else {
            distances = solver.dijkstraWithBudget(source, budget);
        }

        System.out.println("Shortest paths:");

        for (int i = 0; i < n; i++) {
            System.out.println(
                    source + " -> " + i +
                    " = " + distances[i]
            );
        }
    }
}