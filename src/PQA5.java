/*
 * COMP 2140 Fall 2026
 * Priority Queue Interface for use in Assignment 5
 */

public interface PQA5 {
    /**
     * Adds an entry with the given priority to the queue
     * 
     * @param priority Priority to be added
     */
    void insert(int priority);

    /**
     * Removes and returns the largest priority that is currently in the queue
     *
     * @return Largest priority in the queue
     */
    int retrieveMax();

    /**
     * Prints the current array length, followed by the priorities that are
     * currently in the queue, in the order that they are stored in
     * the underlying array
     */
    void printArray();
}
