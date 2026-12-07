import java.util.*;

/** DATA STRUCTURE: SINGLY LINKED LIST (dynamic insertion / deletion of appointments).
 *  ALGORITHMS: LINEAR SEARCH (findByRef, findSlot), TRAVERSAL (toList), INSERTION SORT (insertionSort). */
public class AppointmentList {
    static class Node { Appointment data; Node next; Node(Appointment d) { data = d; } }

    private Node head;
    public int size;
    public static int visited, comparisons;

    public void append(Appointment a) {                 // INSERT at tail
        Node n = new Node(a);
        if (head == null) head = n;
        else { Node c = head; while (c.next != null) c = c.next; c.next = n; }
        size++;
    }
    public Appointment remove(String ref) {             // DELETE by reference no.
        Node prev = null, cur = head;
        while (cur != null) {
            if (cur.data.ref.equals(ref)) {
                if (prev == null) head = cur.next; else prev.next = cur.next;
                size--; return cur.data;
            }
            prev = cur; cur = cur.next;
        }
        return null;
    }
    public Appointment findByRef(String ref) {          // LINEAR SEARCH
        visited = 0;
        for (Node c = head; c != null; c = c.next) { visited++; if (c.data.ref.equals(ref)) return c.data; }
        return null;
    }
    public Appointment findSlot(int day, int min) {     // LINEAR SEARCH: who holds this slot?
        for (Node c = head; c != null; c = c.next) if (c.data.day == day && c.data.min == min) return c.data;
        return null;
    }
    public List<Appointment> toList() {                 // TRAVERSAL
        List<Appointment> l = new ArrayList<>();
        for (Node c = head; c != null; c = c.next) l.add(c.data);
        return l;
    }
    public List<Appointment> toListFor(String studentId) {
        List<Appointment> l = new ArrayList<>();
        for (Appointment a : toList()) if (a.studentId.equals(studentId)) l.add(a);
        return l;
    }
    public static List<Appointment> insertionSort(List<Appointment> in, boolean asc) {   // SORT by date+time
        List<Appointment> a = new ArrayList<>(in);
        comparisons = 0;
        for (int i = 1; i < a.size(); i++) {
            Appointment k = a.get(i); int j = i - 1;
            while (j >= 0) {
                comparisons++;
                boolean shift = asc ? a.get(j).key() > k.key() : a.get(j).key() < k.key();
                if (!shift) break;
                a.set(j + 1, a.get(j)); j--;
            }
            a.set(j + 1, k);
        }
        return a;
    }
}
