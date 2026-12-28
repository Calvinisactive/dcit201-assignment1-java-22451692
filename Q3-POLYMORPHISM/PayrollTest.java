public class PayrollTest {

public static void main(String[] args) {

    Employee[] staff = {
        new Employee("Kwame Mensah", "ST001", 5000),
        new HourlyEmployee("Ama Boateng", "ST002", 25, 180),
        new CommissionEmployee("John Smith", "ST003", 3000, 20000, 0.05),
        new Intern("Akosua Owusu", "ST004")
    };

    System.out.println("STAFF PAYROLL");
    System.out.println("==============================");

    for (Employee employee : staff) {
        System.out.println(employee);
        System.out.println(Payroll.describe(employee));
        System.out.println("--------------------------------");
    }

    System.out.printf("Total Payroll: GHS %.2f%n",
            Payroll.totalPayroll(staff));

    System.out.println("\nBONUS CALCULATIONS");
    System.out.println("==============================");

    Employee employee = staff[0];

    System.out.printf("10%% Bonus: GHS %.2f%n",
            Payroll.calculateBonus(employee));

    System.out.printf("15%% Bonus: GHS %.2f%n",
            Payroll.calculateBonus(employee, 15));
}
}