// Name: Osei Derrick Mensah
// Student ID: 22484814
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
            new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
            new CommissionEmployee("Esi Owusu", "C003", 2000, 10000, 0.05),
            new Intern("Yaw Asante", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println(String.format("Total payroll: GHS %.2f", Payroll.totalPayroll(staff)));
        System.out.println(String.format("Default bonus: GHS %.2f", Payroll.calculateBonus(staff[0])));
        System.out.println(String.format("15 percent bonus: GHS %.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
