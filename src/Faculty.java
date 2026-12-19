import java.util.Vector;

public class Faculty {
    private String _name;
    public University _unnamed_University_;
    public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();
    public Employee _dean;

    public void addInstitute(Institute aInstitute) {
        if (aInstitute._unnamed_Faculty_ != null) throw new IllegalArgumentException("У кафедры уже есть факультет");
        _unnamed_Institute_.add(aInstitute);
        aInstitute._unnamed_Faculty_ = this;
    }

    public void assignDean(Employee aEmployee) {
        if (_unnamed_University_ == null || aEmployee._unnamed_University_ != _unnamed_University_)
            throw new IllegalArgumentException("Сотрудник другого университета");
        if (aEmployee._leads != null && aEmployee._leads != this)
            throw new IllegalArgumentException("Сотрудник уже возглавляет другой факультет");
        if (_dean != null) _dean._leads = null;
        _dean = aEmployee;
        _dean._leads = this;
    }

    public Employee getDean() {
        return this._dean;
    }

    public Faculty(String name) { _name = name; }
    public String toString() { return _name; }
}
