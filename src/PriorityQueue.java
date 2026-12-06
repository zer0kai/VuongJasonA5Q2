/**
 * Name: Jason Vuong
 * Student Number: 7969065
 * Course: Comp 2140 Section A02
 * Assignment: Assignment #5
 * Question: question #2
 * <p>
 * Remarks: Implements a Max heap ADT using arrays
 */


public class PriorityQueue implements PQA5 {
    private int endKey;
    private int[] heap;
    private int numEntries;
    private int size;
    private final int DEFAULT_SIZE = 4;

    /**
     * constructor
     */
    public PriorityQueue() {
        size = DEFAULT_SIZE;
        endKey = 0;
        heap = new int[size];
    }

    /**
     * inserts the new elements, resize and creates a new array if
     * one does not exist.
     *
     * @param priority Priority to be added
     */
    @Override
    public void insert(int priority) {
        if (size == 0) {
            size = DEFAULT_SIZE;
            heap = new int[DEFAULT_SIZE];
        } else if (numEntries == size) {
            heap = upSize();
        }

        heap[endKey] = priority;
        bubbleUp(endKey);

        endKey++;
        numEntries++;
    }

    /**
     * goes from the bottom of the array and moves the elements upwards.
     *
     * @param index - current position in the array
     */
    private void bubbleUp(int index) {
        while (heap[index] > heap[getParent(index)] && index > 0) {
            int parent = getParent(index);

            swap(index, parent);

            index = parent;
        }
    }

    /**
     * swaps two index positions
     *
     * @param first  - first index
     * @param second - second index
     */
    private void swap(int first, int second) {
        int temp;

        temp = heap[first];
        heap[first] = heap[second];
        heap[second] = temp;
    }

    /**
     * calculates the load factor
     *
     * @return - the load factor as a percentage.
     */
    private float getLoadFactor() {
        return ((float) numEntries / size) * 100;
    }

    /**
     * finds the right child of the current index
     *
     * @param parentIndex - the parent index
     * @return - the index of the right child
     */
    private int getRightChild(int parentIndex) {
        return (parentIndex * 2) + 2;
    }

    /**
     * finds the left child of the current index
     *
     * @param parentIndex - the parent index
     * @return - the index of the left child
     */
    private int getLeftChild(int parentIndex) {
        return (parentIndex * 2) + 1;
    }

    /**
     * finds the parent of the current index
     *
     * @param childIndex - the child index
     * @return - the index of the left child
     */
    private int getParent(int childIndex) {
        return (childIndex - 1) / 2;
    }

    /**
     * get the maximum element from the array and reorganizes the array with the max element at index 0
     *
     * @return - the largest element in the array.
     */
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
        }

        return max;
    }

    /**
     * increases the size of the array.
     *
     * @return - the new array
     */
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

    /**
     * decreases the size of the array.
     *
     * @return - the new array
     */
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

    /**
     * recursively moves through the array to swap the largest elements upwards
     *
     * @param curr - the current index
     */
    private void recursivelyBubbleDown(int curr) {
        int left;
        int right;
        int largest;

        left = getLeftChild(curr);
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

    /**
     * figures out if the array is empty
     *
     * @return - true or false
     */
    public boolean isEmpty() {
        return numEntries == 0;
    }

    /**
     * prints the whole array
     */
    @Override
    public void printArray() {
        System.out.println("The current array length is " + size
                + "\nContends: ");
        if (numEntries == 0) {
            System.out.println("None");
        } else {
            for (int i = 0; i < numEntries; i++) {
                System.out.print(heap[i]);
                if (i != numEntries - 1) {
                    System.out.print(",");
                }
            }
        }

        System.out.println();
    }
}
