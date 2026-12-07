/** DATA STRUCTURE: QUEUE (FIFO). One queue per slot: students waiting for a taken slot.
 *  When the slot is released, the student at the FRONT is dequeued and gets the booking. */
public class WaitQueue {
    private static class N { String v; N next; N(String v) { this.v = v; } }
    private N front, rear;
    public int size;

    public void enqueue(String id) {
        N n = new N(id);
        if (rear == null) front = rear = n; else { rear.next = n; rear = n; }
        size++;
    }
    public String dequeue() {
        if (front == null) return null;
        String v = front.v; front = front.next;
        if (front == null) rear = null;
        size--; return v;
    }
    public boolean isEmpty() { return front == null; }
    public boolean contains(String id) { for (N c = front; c != null; c = c.next) if (c.v.equals(id)) return true; return false; }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (N c = front; c != null; c = c.next) sb.append(sb.length() > 0 ? " <- " : "").append(c.v);
        return sb.toString();
    }
}
