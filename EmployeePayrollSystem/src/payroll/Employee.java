package payroll;

public class Employee {

    protected int empId;
    protected String name;
    protected double basicSalary;

    protected double hra;
    protected double da;
    protected double pf;
    protected double grossSalary;
    protected double netSalary;

    public Employee(int empId, String name, double basicSalary) {

        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public void calculateSalary() {

    }

    public void displaySalarySlip() {

        System.out.println("\n========== Salary Slip ==========");
        System.out.println("Employee ID : " + empId);
        System.out.println("Employee Name : " + name);
        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("HRA : " + hra);
        System.out.println("DA : " + da);
        System.out.println("PF : " + pf);
        System.out.println("Gross Salary : " + grossSalary);
        System.out.println("Net Salary : " + netSalary);
        System.out.println("=================================");
    }
}