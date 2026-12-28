//Ampratwum Deborah Serwaa |  22477502 | q3-polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Serwaa", "S001", 4000),
                new HourlyEmployee("Deborah", "H002", 20, 170),
                new CommissionEmployee("David", "C003", 1500, 10000, 0.05),
                new Intern("Rose", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Serwaa's default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Serwaa's 15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
