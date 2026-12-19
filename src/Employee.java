public abstract class Employee {
    private int _ssNo;
    private String _name;
    private String _email;
    public Faculty _leads;
    public University _unnamed_University_;

    public int getSsNo() {
        return this._ssNo;
    }

    public String getName() {
        return this._name;
    }

    public String getEmail() {
        return this._email;
    }

    public void setEmail(String aEmail) {
        this._email = aEmail;
    }

    protected Employee(int code, String name, String email) {
        _ssNo = code;
        _name = name;
        setEmail(email);
    }
    public String toString() { return _name + " № " + _ssNo; }
}
