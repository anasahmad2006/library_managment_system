package lib;

import java.io.Serializable;
import java.util.ArrayList;

public class CustomPriorityQueue<T extends Comparable<T>> implements Serializable {
    private ArrayList<T> heap;

    public CustomPriorityQueue() {
        this.heap = new ArrayList<>();
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i+1; }
    private int rightChild(int i) { return 2 * i +2; }

    public ArrayList<T> getElements() {
        return this.heap;
    }

    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void add(T element) {
        heap.add(element);
        siftUp(heap.size() - 1);
    }

    private void siftUp(int i) {
        while (i > 0 && heap.get(parent(i)).compareTo(heap.get(i)) < 0) {
            swap(parent(i), i);
            i = parent(i);
        }
    }

    public T poll() {
        if (heap.isEmpty()) return null;
        if (heap.size() == 1) return heap.remove(0);

        T root = heap.get(0);
        heap.set(0, heap.remove(heap.size() - 1));
        maxHeapIfy(0);
        return root;
    }

    private void maxHeapIfy(int i) {
        int maxIndex = i;
        int left = leftChild(i);
        int right = rightChild(i);

        if (left < heap.size() && heap.get(left).compareTo(heap.get(maxIndex)) > 0) {
            maxIndex = left;
        }
        if (right < heap.size() && heap.get(right).compareTo(heap.get(maxIndex)) > 0) {
            maxIndex = right;
        }
        if (i != maxIndex) {
            swap(i, maxIndex);
            maxHeapIfy(maxIndex);
        }
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void addAll(CustomPriorityQueue<T> otherQueue) {
        for (T element : otherQueue.heap) {
            this.add(element);
        }
    }
}