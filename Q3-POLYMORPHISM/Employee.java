public class Employee {

private String name;
private String staffID;
private double monthlySalary;

public Employee(String name, String staffID, double monthlySalary) {
    this.name = name;
    this.staffID = staffID;
    this.monthlySalary = monthlySalary;
}

public String getName() {
    return name;
}

public String getStaffID() {
    return staffID;
}

public double getMonthlySalary() {
    return monthlySalary;
}

public double calculatePay() {
    return monthlySalary;
}

public String getRole() {
    return "Salaried";
}

@Override
public String toString() {
    return "Staff ID: " + getStaffID()
            + " | Name: " + getName()
            + " | Role: " + getRole()
            + " | Pay: GHS " + String.format("%.2f", calculatePay());
}
}
