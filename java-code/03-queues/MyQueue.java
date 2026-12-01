// The Queue ADT: WHAT operations exist, not HOW they are stored
public interface MyQueue<T> {
    void enqueue(T item);   // add at the rear
    T dequeue();            // remove from the front
    T peek();               // look at the front
    boolean isEmpty();
    int size();
}
// Implementations: LinkedQueue (linked list), CircularQueue (array)
// java.util.Queue is the real interface: offer / poll / peek
