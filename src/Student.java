public class Student {
    public String id, name, college, course, pass;
    public Student(String id, String name, String college, String course, String pass) {
        this.id = id; this.name = name; this.college = college; this.course = course; this.pass = pass;
    }
    public String json() {
        return "{\"id\":\"" + id + "\",\"name\":\"" + Main.esc(name) + "\",\"college\":\"" + Main.esc(college) +
               "\",\"course\":\"" + Main.esc(course) + "\"}";
    }
}
