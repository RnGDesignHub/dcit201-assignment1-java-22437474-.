// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) { double total = 0; for (Employee employee : staff) total += employee.calculatePay(); return total; }
    public static double calculateBonus(Employee employee) { return calculateBonus(employee, 10); }
    public static double calculateBonus(Employee employee, double percent) { return employee.calculatePay() * percent / 100; }
    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        if (employee instanceof CommissionEmployee commission) return employee.getName() + " sold GHS " + commission.getSalesTotal() + ".";
        return employee.getName() + " is on a fixed amount.";
    }
}
