package payroll;

import java.util.Scanner;

public class PayrollManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary : ");
        double basic = sc.nextDouble();

        // Polymorphism
        Employee emp = new PermanentEmployee(id, name, basic);

        emp.calculateSalary();

        emp.displaySalarySlip();

        sc.close();
    }
}