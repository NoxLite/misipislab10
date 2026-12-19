import java.util.Vector;

public class University {
    private String _name;
    public Vector<Employee> _unnamed_Employee_ = new Vector<Employee>();
    public Vector<Faculty> _unnamed_Faculty_ = new Vector<Faculty>();
    public Vector<Project> _unnamed_Project_ = new Vector<Project>();
    public Vector<Course> _unnamed_Course_ = new Vector<Course>();

    public void addFaculty(Faculty aFaculty) {
        if (aFaculty._unnamed_University_ != null) throw new IllegalArgumentException("Уже зарегистрировано");
        _unnamed_Faculty_.add(aFaculty);
        aFaculty._unnamed_University_ = this;
    }

    public void addEmployee(Employee aEmployee) {
        for (Employee e : _unnamed_Employee_)
            if (e.getSsNo() == aEmployee.getSsNo()) throw new IllegalArgumentException("Такой социальный код уже есть");
        if (aEmployee._unnamed_University_ != null) throw new IllegalArgumentException("Уже зарегистрировано");
        _unnamed_Employee_.add(aEmployee);
        aEmployee._unnamed_University_ = this;
    }

    public int getEmployeeCount() {
        return _unnamed_Employee_.size();
    }

    public void addProject(Project aProject) {
        if (aProject._unnamed_University_ != null) throw new IllegalArgumentException("Уже зарегистрировано");
        _unnamed_Project_.add(aProject);
        aProject._unnamed_University_ = this;
    }

    public void addCourse(Course aCourse) {
        for (Course c : _unnamed_Course_)
            if (c.getId() == aCourse.getId()) throw new IllegalArgumentException("Номер курса уже занят");
        if (aCourse._unnamed_University_ != null) throw new IllegalArgumentException("Уже зарегистрировано");
        _unnamed_Course_.add(aCourse);
        aCourse._unnamed_University_ = this;
    }

    public University(String name) {
        _name = name;
    }

    public String toString() { return _name; }
}
