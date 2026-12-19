import java.util.Vector;

public class ResearchAssociate extends Employee {
    private String _fieldOfStudy;
    public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();
    public Vector<Project> _unnamed_Project_ = new Vector<Project>();

    public void setFieldOfStudy(String aFieldOfStudy) {
        this._fieldOfStudy = aFieldOfStudy;
    }

    public String getFieldOfStudy() {
        return this._fieldOfStudy;
    }

    public void joinProject(Project aProject, int aHours) {
        if (_unnamed_Project_.contains(aProject)) throw new IllegalArgumentException("Участие уже зарегистрировано");
        Participation record = new Participation(this, aProject, aHours);
        aProject.participations.add(record);
        aProject._unnamed_ResearchAssociate_.add(this);
        _unnamed_Project_.add(aProject);
    }

    public ResearchAssociate(int code, String name, String email, String field) {
        super(code, name, email);
        setFieldOfStudy(field);
    }
}
