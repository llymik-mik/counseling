/** DATA STRUCTURE: ARRAY (fixed size, index 1..31 = December days).
 *  Each cell holds a sorted int[] of slot start times (minutes from midnight), or null if no schedule.
 *  ALGORITHM: BINARY SEARCH on the sorted slot array.
 *  >> Edit the slots below to match the counselor's real schedule. 810 = 1:30 PM (13*60+30). */
public class ScheduleCalendar {
    public int[][] slots = new int[32][];
    public static int steps;

    public ScheduleCalendar() {
        slots[8]  = new int[]{810, 870, 930};   // 1:30, 2:30, 3:30 PM
        slots[24] = new int[]{540, 600, 660};   // 9:00, 10:00, 11:00 AM
        slots[31] = new int[]{540, 600};        // 9:00, 10:00 AM
    }
    public String openDays() {
        StringBuilder sb = new StringBuilder("[");
        for (int d = 1; d <= 31; d++) if (slots[d] != null) sb.append(sb.length() > 1 ? "," : "").append(d);
        return sb.append("]").toString();
    }
    public static int binarySearch(int[] a, int target) {
        int lo = 0, hi = a.length - 1; steps = 0;
        while (lo <= hi) {
            steps++;
            int mid = (lo + hi) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }
}
