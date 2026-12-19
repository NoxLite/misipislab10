import java.util.Date;
import java.util.Vector;

public class Project {
    private String _name;
    private Date _start;
    private Date _end;
    public Vector<ResearchAssociate> _unnamed_ResearchAssociate_ = new Vector<ResearchAssociate>();
    public University _unnamed_University_;

    public String getName() {
        return this._name;
    }

    public Date getStart() {
        return new Date(_start.getTime());
    }

    public Date getEnd() {
        return new Date(_end.getTime());
    }

    final Vector<Participation> participations = new Vector<>();

    public Project(String name, Date start, Date end) {
        if (end.before(start)) throw new IllegalArgumentException("Окончание раньше начала");
        _name = name;
        _start = new Date(start.getTime());
        _end = new Date(end.getTime());
    }
    public String toString() { return _name; }
}
