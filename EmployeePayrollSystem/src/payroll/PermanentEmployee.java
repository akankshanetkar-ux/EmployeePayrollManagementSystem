package payroll;

public class PermanentEmployee extends Employee {

    public PermanentEmployee(int empId, String name, double basicSalary) {

        super(empId, name, basicSalary);
    }

    @Override
    public void calculateSalary() {

        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        pf = basicSalary * 0.12;

        grossSalary = basicSalary + hra + da;
        netSalary = grossSalary - pf;
    }
}