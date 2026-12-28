public class CommissionEmployee extends Employee {


Java
private double salesTotal;
private double commissionRate;

public CommissionEmployee(String name, String staffID,
                          double baseSalary, double salesTotal,
                          double commissionRate) {
    super(name, staffID, baseSalary);
    this.salesTotal = salesTotal;
    this.commissionRate = commissionRate;
}

@Override
public double calculatePay() {
    return super.calculatePay() + (salesTotal * commissionRate);
}

@Override
public String getRole() {
    return "Commission";
}

public double getSalesTotal() {
    return salesTotal;
}
}