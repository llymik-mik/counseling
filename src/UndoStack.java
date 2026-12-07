import java.util.*;

/** DATA STRUCTURE: STACK (LIFO), array based. Stores the student's actions so "Undo" reverses the latest one. */
public class UndoStack {
    public static class Action {
        public String type; public Appointment snap;   // type: ADD, CANCEL, UPDATE, STATUS
        public Action(String type, Appointment a) { this.type = type; this.snap = a.copy(); }
    }
    private Action[] arr = new Action[16];
    private int top = -1;

    public void push(Action a) { if (top == arr.length - 1) arr = Arrays.copyOf(arr, arr.length * 2); arr[++top] = a; }
    public Action pop() { return top < 0 ? null : arr[top--]; }
    public List<String> types() { List<String> l = new ArrayList<>(); for (int i = top; i >= 0; i--) l.add(arr[i].type); return l; }
}
