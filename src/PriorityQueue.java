public class PriorityQueue implements PQA5 {
    private int endKey;
    private int[] heap;
    private int numEntries;
    private int size;
    private final int DEFAULT_SIZE = 4;

    public PriorityQueue() {
        size = DEFAULT_SIZE;
        endKey = 0;
        heap = new int[size];
    }

    @Override
    public void insert(int priority) {
        if (size == 0) {
            size = DEFAULT_SIZE;
            heap = new int[DEFAULT_SIZE];
        } else if (numEntries == size) {
            upSize();
        }

        heap[endKey] = priority;
        bubbleUp(endKey);

        endKey++;
        numEntries++;
    }

    private void recursiveBubbleUp(int index) {
        if (index > 0) {
            int parent = getParent(index);

            if (heap[index] > heap[parent]) {
                swap(index, parent);

                recursiveBubbleUp(parent);
            }
        }
    }

    private void bubbleUp(int index) {
        while (heap[index] > heap[getParent(index)] && index > 0) {
            int parent = getParent(index);

            swap(index, parent);

            index = parent;
        }
    }

    private void swap(int first, int second) {
        int temp;

        temp = heap[first];
        heap[first] = heap[second];
        heap[second] = temp;
    }

    private float getLoadFactor() {
        return ((float) numEntries / size) * 100;
    }

    private int getRightChild(int parentIndex) {
        return (parentIndex * 2) + 2;
    }

    private int getleftChild(int parentIndex) {
        return (parentIndex * 2) + 1;
    }

    private int getParent(int childIndex) {
        return (childIndex - 1) / 2;
    }

    @Override
    public int retrieveMax() {
        int firstElement = 0;
        int lastElement = numEntries - 1;
        int max = 0;

        if (isEmpty()) {
            System.out.println("the heap is empty");
        } else {
            max = heap[firstElement];
            swap(firstElement, lastElement);
            numEntries--;
            recursivelyBubbleDown(firstElement);
        }

        if (getLoadFactor() <= 25) {
            heap = downSize();
            System.out.println("new size " + size);
        }

        return max;
    }

    private int[] upSize() {
        int[] newHeap;
        int newSize;

        newSize = size * 2;
        newHeap = new int[newSize];

        for (int i = 0; i < numEntries; i++) {
            newHeap[i] = heap[i];
        }

        size = newSize;
        return newHeap;
    }

    private int[] downSize() {
        int[] newHeap;
        int newSize;

        newSize = size / 2;
        newHeap = new int[newSize];

        for (int i = 0; i < numEntries; i++) {
            newHeap[i] = heap[i];
        }

        size = newSize;
        return newHeap;
    }

    private void recursivelyBubbleDown(int curr) {
        int left;
        int right;
        int largest;

        left = getleftChild(curr);
        right = getRightChild(curr);
        largest = curr;

        if (left < numEntries && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < numEntries && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != curr) {
            swap(curr, largest);
            recursivelyBubbleDown(largest);
        }
    }

    public boolean isEmpty() {
        return numEntries == 0;
    }

    @Override
    public void printArray() {
        for (int i = 0; i < numEntries; i++) {
            System.out.print(heap[i]);
            if (i != numEntries - 1) {
                System.out.print(",");
            }
        }
        System.out.println();
    }
}
