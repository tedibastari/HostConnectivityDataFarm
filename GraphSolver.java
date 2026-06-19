import java.util.*;

public class GraphSolver {

    int n;
    ArrayList<ArrayList<Edge>> graph;

    public GraphSolver(int n) {
        this.n = n;

        graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
    }

    public void addEdge(int from, int to, double weight) {
        graph.get(from).add(new Edge(to, weight));
    }

    public double[] dijkstra(int source) {

        double[] dist = new double[n];

        Arrays.fill(dist, Double.POSITIVE_INFINITY);

        dist[source] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>();

        pq.add(new State(source, 0, 0));

        while (!pq.isEmpty()) {

            State current = pq.poll();

            if (current.distance > dist[current.node]) {
                continue;
            }

            for (Edge edge : graph.get(current.node)) {

                double newDist =
                        current.distance + edge.weight;

                if (newDist < dist[edge.to]) {

                    dist[edge.to] = newDist;

                    pq.add(
                            new State(
                                    edge.to,
                                    newDist,
                                    current.edgesUsed + 1
                            )
                    );
                }
            }
        }

        return dist;
    }

    public double[] dijkstraWithBudget(int source, int budget) {

        double[][] dist = new double[n][budget + 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Double.POSITIVE_INFINITY);
        }

        dist[source][0] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>();

        pq.add(new State(source, 0, 0));

        while (!pq.isEmpty()) {

            State current = pq.poll();

            if (current.edgesUsed == budget) {
                continue;
            }

            for (Edge edge : graph.get(current.node)) {

                int newEdgesUsed =
                        current.edgesUsed + 1;

                double newDist =
                        current.distance + edge.weight;

                if (newDist < dist[edge.to][newEdgesUsed]) {

                    dist[edge.to][newEdgesUsed] = newDist;

                    pq.add(
                            new State(
                                    edge.to,
                                    newDist,
                                    newEdgesUsed
                            )
                    );
                }
            }
        }

        double[] result = new double[n];

        for (int i = 0; i < n; i++) {

            result[i] = Double.POSITIVE_INFINITY;

            for (int j = 0; j <= budget; j++) {
                result[i] = Math.min(result[i], dist[i][j]);
            }
        }

        return result;
    }
}