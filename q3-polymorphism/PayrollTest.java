// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = { new Employee("Ama Mensah", "S001", 5000), new HourlyEmployee("Kojo Asare", "H002", 25, 170), new CommissionEmployee("Esi Owusu", "C003", 2000, 10000, 0.05), new Intern("Yaw Boateng", "I004") };
        for (Employee employee : staff) { System.out.println(employee); System.out.println(Payroll.describe(employee)); }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));
    }
}
