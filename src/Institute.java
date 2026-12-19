import java.util.Vector;

public class Institute {
    private String _name;
    private String _address;
    public Faculty _unnamed_Faculty_;
    public Vector<ResearchAssociate> _unnamed_ResearchAssociate_ = new Vector<ResearchAssociate>();

    public void addResearchAssociate(ResearchAssociate aEmployee) {
        if (_unnamed_ResearchAssociate_.contains(aEmployee)) throw new IllegalArgumentException("Уже закреплён");
        _unnamed_ResearchAssociate_.add(aEmployee);
        aEmployee._unnamed_Institute_.add(this);
    }

    public Institute(String name, String address) {
        _name = name;
        _address = address;
    }
    public String toString() { return _name + " (" + _address + ")"; }
}
