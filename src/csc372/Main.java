package csc372;

public class Main {	

    public static void main(String[] args) {
        
        Employee employee = new Employee("Anjita", "Panta", 1001);
        employee.employeeSummary();

        System.out.println();

        
        Manager mgr = new Manager("Barack", "Obama", 2002, "President");
        mgr.employeeSummary();
    }

}