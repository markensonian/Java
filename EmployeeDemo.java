// src/unex/hw/EmployeeDemo.java
package unex.hw;

import unex.hr.Employee;
import unex.hr.HourlyEmployee;
import unex.hr.SalaryEmployee;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EmployeeDemo {
    // Header: Demo creates employees, prints details, weekly pay, and total payroll with NumberFormat.
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(); //<> takes generic type in the definition and any class as a parameter during the calling. The idea is to allow type (Integer, String, … etc and user-defined types) to be a parameter to methods, classes, and interface
        employees.add(new HourlyEmployee("Ava", "Nguyen", "Support", "(310)555-1200", 28.5, 38));
        employees.add(new HourlyEmployee("Liam", "Ortiz", "Ops", "415-555-3344", 24.0, 40));
        employees.add(new SalaryEmployee("Maya", "Rossi", "Engineering", "212.555.7788", 130000));
        employees.add(new SalaryEmployee("Ethan", "Kim", "Marketing", "6265554411", 104000));
        employees.add(new HourlyEmployee("Noah", "Singh", "Support", "(213)555-9090", 30.0, 20));

        System.out.println("All Employees:");
        for (Employee e : employees) System.out.println(e);

        NumberFormat money = NumberFormat.getCurrencyInstance(Locale.US);
        double total = 0.0;

        System.out.println("\nWeekly Pay:");
        for (Employee e : employees) {
            double weekly = e.pay();
            total += weekly;
            System.out.println(e.getName() + " -> " + money.format(weekly));
        }

        System.out.println("\nTotal Weekly Payroll: " + money.format(total));
    }
}
