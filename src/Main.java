//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PriorityQueue priorityQueue = new PriorityQueue();

        priorityQueue.insert(1);

        priorityQueue.insert(2);

        priorityQueue.insert(3);
        priorityQueue.insert(4);
        priorityQueue.insert(5);
        priorityQueue.insert(6);
        priorityQueue.insert(7);
        priorityQueue.printArray();

        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.retrieveMax());
        }

    }
}