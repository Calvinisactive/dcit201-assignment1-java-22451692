public class Intern extends Employee {

public Intern(String name, String staffID) {
    super(name, staffID, 1200);
}

@Override
public String getRole() {
    return "Intern";
}
}