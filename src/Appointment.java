public class Appointment {
    public String ref, studentId, studentName, status, reason, why = "";
    public int day, min;
    public long deadline;

    public Appointment(String ref, Student s, int day, int min, String status, String reason, long deadline) {
        this.ref = ref; this.studentId = s.id; this.studentName = s.name;
        this.day = day; this.min = min; this.status = status; this.reason = reason; this.deadline = deadline;
    }
    public int key() { return day * 1440 + min; }   // sort key: date + time
    public Appointment copy() {
        Appointment a = new Appointment(ref, new Student(studentId, studentName, "", "", ""), day, min, status, reason, deadline);
        a.why = why; return a;
    }
    public String json() {
        return "{\"ref\":\"" + ref + "\",\"name\":\"" + Main.esc(studentName) + "\",\"day\":" + day + ",\"min\":" + min +
               ",\"status\":\"" + status + "\",\"reason\":\"" + Main.esc(reason) + "\",\"deadline\":" + deadline +
               ",\"why\":\"" + why + "\"}";
    }
}
