public class Participation {
    private int _hours;

    public int getHours() {
        return this._hours;
    }

    public void setHours(int aHours) {
        if (aHours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        this._hours = aHours;
    }

    public final ResearchAssociate employee;
    public final Project project;

    public Participation(ResearchAssociate employee, Project project, int hours) {
        this.employee = employee;
        this.project = project;
        setHours(hours);
    }
}
