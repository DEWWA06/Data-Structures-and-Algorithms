import java.util.Arrays;

public class DSAHeap {
    private DSAHeapEntry[] heap;
    private int count;
    private int capacity;

    public DSAHeap(int maxSize) {
        capacity = maxSize;
        heap = new DSAHeapEntry[capacity];
        count = 0;
    }

    // Returns the current number of elements in the heap
    public int getCount() {
        return count;
    }

    // Returns a copy of the heap array containing only valid elements
    public DSAHeapEntry[] getHeapArray() {
        return Arrays.copyOf(heap, count);
    }

    public void add(int priority, Object value) {
        if (count == capacity) {
            throw new IllegalStateException("Heap is full");
        }
        DSAHeapEntry newEntry = new DSAHeapEntry(priority, value);
        heap[count] = newEntry;
        trickleUp(count);
        count++;
    }

    public DSAHeapEntry remove() {
        if (count == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        DSAHeapEntry root = heap[0];
        heap[0] = heap[count - 1];
        count--;
        trickleDown(0);
        return root;
    }

    public void display() {
        for (int i = 0; i < count; i++) {
            System.out.println("Priority: " + heap[i].getPriority() + ", Value: " + heap[i].getValue());
        }
    }

    private void trickleUp(int index) {
        int parentIdx = (index - 1) / 2;
        DSAHeapEntry bottom = heap[index];

        while (index > 0 && heap[parentIdx].getPriority() < bottom.getPriority()) {
            heap[index] = heap[parentIdx];
            index = parentIdx;
            parentIdx = (parentIdx - 1) / 2;
        }
        heap[index] = bottom;
    }

    private void trickleDown(int index) {
        int largerChild;
        DSAHeapEntry top = heap[index];

        while (index < count / 2) {
            int leftChild = 2 * index + 1;
            int rightChild = leftChild + 1;

            if (rightChild < count && heap[leftChild].getPriority() < heap[rightChild].getPriority()) {
                largerChild = rightChild;
            } else {
                largerChild = leftChild;
            }

            if (top.getPriority() >= heap[largerChild].getPriority()) {
                break;
            }

            heap[index] = heap[largerChild];
            index = largerChild;
        }
        heap[index] = top;
    }

    public void heapify(DSAHeapEntry[] array) {
        if (array.length > capacity) {
            throw new IllegalArgumentException("Input array exceeds heap capacity.");
        }

        System.arraycopy(array, 0, heap, 0, array.length);
        count = array.length;

        for (int i = count / 2 - 1; i >= 0; i--) {
            trickleDown(i);
        }
    }

    public void heapSort() {
        int originalCount = count;

        for (int i = count - 1; i > 0; i--) {
            DSAHeapEntry temp = heap[0];
            heap[0] = heap[i];
            heap[i] = temp;

            count--;
            trickleDown(0);
        }

        count = originalCount;
    }
}

