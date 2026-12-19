import java.util.Vector;

public class Lecturer extends ResearchAssociate {
    public Vector<Course> _teaches = new Vector<Course>();

    public void assignCourse(Course aCourse) {
        if (_teaches.contains(aCourse)) throw new IllegalArgumentException("Курс уже назначен");
        _teaches.add(aCourse);
        aCourse._teaches.add(this);
    }

    public float getWeeklyHours() {
        float total = 0;
        for (Course course : _teaches) total += course.getHours();
        return total;
    }

    public Lecturer(int code, String name, String email, String field) {
        super(code, name, email, field);
    }
}
