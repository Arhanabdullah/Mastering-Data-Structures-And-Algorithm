package Java.QueueCollectionFramework;
import java.util.ArrayDeque;
import java.util.Deque;
public class deque {
    
    public static void main(String[] args) {
        // Deque is a double ended queue. It can be used as a stack and queue both.
        // It is an interface. It extends the Queue interface. It has two sub interfaces
        // ArrayDeque and LinkedList. It has two implementations ArrayDeque and
        // LinkedList. It is not thread-safe. It does not have any capacity restrictions.
        // It can grow as much as memory allows.
        Deque<Integer> dq = new ArrayDeque<>();
        //addFisrt() and addLast() methods are used to add elements at the front and end of the deque respectively.
        //offerFirst() and offerLast() methods are used to add elements at the front and end of the deque respectively. The difference between add and offer methods is that add methods throw an exception if the deque is full, while offer methods return false.
        // for removing elements from the deque we can use removeFirst() and removeLast() methods
        // for removing elements from the deque we can use pollFirst() and pollLast() methods
        dq.addFirst(10);
        dq.offerFirst(30);
        dq.addLast(40);
        dq.offerLast(20);
        System.out.println("Deque: " + dq);

        dq.removeFirst();
        dq.pollLast();
        System.out.println("Deque after removing elements: " + dq);
    }
}
