import java.util.*;

PriorityQueue<Integer> minPQ = new PriorityQueue<>();                       // min-heap
PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder()); // max-heap

record Task(String name, int priority) {}
PriorityQueue<Task> tasks = new PriorityQueue<>(Comparator.comparingInt(Task::priority));
tasks.offer(new Task("email", 3));
tasks.offer(new Task("server down", 1));
tasks.poll();      // Task[name=server down, priority=1]

// Top-k largest with a min-heap of size k: O(n log k)
PriorityQueue<Integer> top = new PriorityQueue<>();
for (int x : nums) { top.offer(x); if (top.size() > k) top.poll(); }
