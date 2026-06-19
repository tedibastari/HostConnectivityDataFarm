public class State implements Comparable<State> {
    int node;
    double distance;
    int edgesUsed;

    public State(int node, double distance, int edgesUsed) {
        this.node = node;
        this.distance = distance;
        this.edgesUsed = edgesUsed;
    }

    @Override
    public int compareTo(State other) {
        return Double.compare(this.distance, other.distance);
    }
}