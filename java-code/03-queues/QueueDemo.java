import java.util.*;

Queue<Integer> q = new LinkedList<>();     // a real linked list!
q.offer(5);            // enqueue, O(1)
q.offer(9);
int first = q.poll();  // dequeue -> 5, returns null if empty
int next = q.peek();   // look at front -> 9

Deque<Integer> dq = new ArrayDeque<>();    // usually faster in practice
dq.offerFirst(1);  dq.offerLast(2);         // a deque works at both ends
dq.pollFirst();    dq.pollLast();

PriorityQueue<Integer> pq = new PriorityQueue<>();   // min-heap
pq.offer(7); pq.offer(2); pq.offer(5);
pq.poll();     // -> 2 (smallest first), O(log n)
