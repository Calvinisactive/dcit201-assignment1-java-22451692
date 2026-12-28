public class Payroll {

public static double totalPayroll(Employee[] staff) {
    double total = 0;

    for (Employee employee : staff) {
        total += employee.calculatePay();
    }

    return total;
}

public static double calculateBonus(Employee employee) {
    return employee.calculatePay() * 0.10;
}

public static double calculateBonus(Employee employee, double percent) {
    return employee.calculatePay() * (percent / 100);
}

public static String describe(Employee employee) {

    if (employee instanceof HourlyEmployee hourly) {
        return hourly.getName() + " worked "
                + hourly.getHoursWorked() + " hours.";
    }

    if (employee instanceof CommissionEmployee commission) {
        return commission.getName() + " made sales worth GHS "
                + String.format("%.2f", commission.getSalesTotal()) + ".";
    }

    if (employee instanceof Intern) {
        return employee.getName() + " receives a fixed stipend.";
    }

    return employee.getName() + " receives a monthly salary.";
}
}