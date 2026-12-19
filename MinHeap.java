
import java.util.ArrayList;

public class MinHeap {

    public static class HeapNode {

        public int source;
        public int destination;
        public double weight;

        public HeapNode(int source, int destination, double weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private ArrayList<HeapNode> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void insert(int source, int destination, double weight) {

        HeapNode node = new HeapNode(source, destination, weight);

        heap.add(node);

        int current = heap.size() - 1;

        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap.get(parent).weight <= heap.get(current).weight) {
                break;
            }

            swap(parent, current);

            current = parent;
        }
    }

    public HeapNode extractMin() {

        if (heap.isEmpty()) {
            return null;
        }

        HeapNode min = heap.get(0);

        HeapNode last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, last);

            heapify(0);
        }

        return min;
    }

    private void heapify(int index) {

        int smallest = index;

        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < heap.size()
                && heap.get(left).weight < heap.get(smallest).weight) {

            smallest = left;
        }

        if (right < heap.size()
                && heap.get(right).weight < heap.get(smallest).weight) {

            smallest = right;
        }

        if (smallest != index) {

            swap(index, smallest);

            heapify(smallest);
        }
    }

    private void swap(int i, int j) {

        HeapNode temp = heap.get(i);

        heap.set(i, heap.get(j));

        heap.set(j, temp);
    }
}
