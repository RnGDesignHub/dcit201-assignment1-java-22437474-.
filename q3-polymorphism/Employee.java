// Name: Emmanuel Ameyaw | Student ID: 22437474 | Question 3
public class Employee {
    private final String name, staffId;
    private final double monthlySalary;
    public Employee(String name, String staffId, double monthlySalary) { this.name = name; this.staffId = staffId; this.monthlySalary = monthlySalary; }
    public String getName() { return name; }
    public String getStaffId() { return staffId; }
    public double calculatePay() { return monthlySalary; }
    public String getRole() { return "Salaried"; }
    @Override public String toString() { return String.format("%s | %s | %s | Pay: GHS %.2f", getStaffId(), getName(), getRole(), calculatePay()); }
}
