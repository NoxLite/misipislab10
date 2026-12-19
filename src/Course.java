import java.util.Vector;

public class Course {
    private String _name;
    private int _id;
    private float _hours;
    public Vector<Lecturer> _teaches = new Vector<Lecturer>();
    public University _unnamed_University_;

    public int getId() {
        return this._id;
    }

    public String getName() {
        return this._name;
    }

    public float getHours() {
        return this._hours;
    }

    public Course(int id, String name, float hours) {
        if (!Float.isFinite(hours) || hours <= 0) throw new IllegalArgumentException("Некорректное число часов");
        _id = id;
        _name = name;
        _hours = hours;
    }
    public String toString() { return _id + ". " + _name + " (" + _hours + " ч/нед.)"; }
}
