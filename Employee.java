package com.pratik.app;

/**
 * Hello world!
 *
 */
//SET 4
//Pratik Mukherjee- RA2511056010122- Done Viva- Pre- 13/04/2026
//Sahil Mandal- RA2511056010097- Done Viva- Pre- 13/04/2026
//C1
public class Employee{
    String name;
    int age;
    String department;

    public Employee(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
}
class HireRecord {
    Employee employee;

    public HireRecord(String name, int age, String department) {
        employee = new Employee(name, age, department);
    }
}
//C2
class EmployeeViewer {
    Employee employee;

    public EmployeeViewer(Employee employee) {
        this.employee = employee;
    }

    void display() {
        System.out.println("Name: " + employee.name +
                           ", Age: " + employee.age +
                           ", Dept: " + employee.department);
    }
}
//C3
class SalaryTracker {
    Employee employee;

    public SalaryTracker(Employee employee) {
        this.employee = employee;
    }

    int getTotalBonus(int[] bonuses) {
        int sum = 0;
        for (int i = 0; i < bonuses.length; i++) {
            sum += bonuses[i];
        }
        return sum;
    }
}
//C4    
class AttendanceChecker {
    Employee employee;

    public AttendanceChecker(Employee employee) {
        this.employee = employee;
    }

    boolean fullyPresent(int[] attendance, int minDays) {
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] > minDays) {
                return true;
            }
        }
        return false;
    }
}
//C5    
class DeptDesk {
    Employee employee;

    public DeptDesk(Employee employee) {
        this.employee = employee;
    }

    void validateDept(String[] approvedDepts) {
        for (int i = 0; i < approvedDepts.length; i++) {
            if (employee.department.equals(approvedDepts[i])) {
                System.out.println(employee.name + " is in an approved department.");
                return;
            }
        }
        System.out.println("Department not approved.");
    }
}
//C6
class HRReport {
    Employee employee;
    int totalBonus;
    boolean present;

    public HRReport(Employee employee, int totalBonus, boolean present) {
        this.employee = employee;
        this.totalBonus = totalBonus;
        this.present = present;
    }

    void printReport() {
        System.out.println("Name: " + employee.name);
        System.out.println("Total Bonus: " + totalBonus);
        System.out.println("Attendance: " + (present ? "Fully Present" : "Not Fully Present"));
    }
}
//Main Function
class MainApp {
    public static void main(String[] args) {

        int[] bonuses = {3000, 5000, 2000};
        String[] approvedDepts = {"Engineering", "Finance"};

        // C1
        HireRecord hr = new HireRecord("Ravi", 28, "Engineering");

        // C2
        EmployeeViewer ev = new EmployeeViewer(hr.employee);
        ev.display();

        // C3
        SalaryTracker st = new SalaryTracker(hr.employee);
        int totalBonus = st.getTotalBonus(bonuses);

        // C4
        AttendanceChecker ac = new AttendanceChecker(hr.employee);
        boolean present = true;

        // C5
        DeptDesk dd = new DeptDesk(hr.employee);
        dd.validateDept(approvedDepts);

        // C6
        HRReport report = new HRReport(hr.employee, totalBonus, present);
        report.printReport();
    }
}