// Simple Min-Heap used by Prim algorithm.
public class MinHeap {
    private int[] vertex;
    private int[] parent;
    private double[] weight;
    private int size;
    public MinHeap(int capacity) {
        vertex = new int[capacity + 1];
        parent = new int[capacity + 1];
        weight = new double[capacity + 1];
        size = 0;
    }
    public void insert(int v, double w, int p) {
        size++;
        vertex[size] = v; weight[size] = w; parent[size] = p;
        int i = size;
        while (i > 1 && weight[i] < weight[i / 2]) { swap(i, i / 2); i = i / 2; }
    }
    public int removeMin() {
        int answer = vertex[1];
        vertex[1] = vertex[size]; weight[1] = weight[size]; parent[1] = parent[size];
        size--;
        int i = 1;
        while (i * 2 <= size) {
            int child = i * 2;
            if (child + 1 <= size && weight[child + 1] < weight[child]) child++;
            if (weight[i] <= weight[child]) break;
            swap(i, child); i = child;
        }
        return answer;
    }
    public double getMinWeight() { return weight[1]; }
    public int getMinParent() { return parent[1]; }
    public boolean isEmpty() { return size == 0; }
    private void swap(int a, int b) {
        int tempV = vertex[a]; vertex[a] = vertex[b]; vertex[b] = tempV;
        int tempP = parent[a]; parent[a] = parent[b]; parent[b] = tempP;
        double tempW = weight[a]; weight[a] = weight[b]; weight[b] = tempW;
    }
}
