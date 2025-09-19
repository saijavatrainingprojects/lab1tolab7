package sample;

import java.util.concurrent.PriorityBlockingQueue;

public class PriorityQueueSample {
public void priorityBlockingQueueSampledemo() throws InterruptedException {
	// Create a PriorityBlockingQueue to hold Integer elements.
    // Integers have a natural ordering, so the smallest integer will have the highest priority.
    PriorityBlockingQueue<Integer> taskQueue = new PriorityBlockingQueue<>();

    // Add elements to the queue.
    System.out.println("Adding tasks to the queue...");
    taskQueue.put(10); // Low priority
    taskQueue.put(5);  // Medium priority
    taskQueue.put(1);  // High priority
    taskQueue.put(8);  // Medium priority

    System.out.println("Current queue state: " + taskQueue); // Note: internal order might not reflect priority visually in print

    // Simulate a consumer thread taking tasks.
    System.out.println("\nConsuming tasks from the queue (in priority order)...");
    while (!taskQueue.isEmpty()) {
        Integer task = taskQueue.take(); // take() blocks if the queue is empty until an element is available.
        System.out.println("Processing task: " + task);
        Thread.sleep(500); // Simulate some work
    }

    System.out.println("\nAll tasks processed.");
}

}



