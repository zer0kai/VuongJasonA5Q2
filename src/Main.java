//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PriorityQueue priorityQueue = new PriorityQueue();

        priorityQueue.insert(10);
        priorityQueue.insert(20);
        priorityQueue.insert(5);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(30);
        priorityQueue.insert(15);
        priorityQueue.printArray();

        while (!priorityQueue.isEmpty()) {
            System.out.println("get: " + priorityQueue.retrieveMax());
            priorityQueue.printArray();
        }
    }
}