
package com.employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    // Search employee
    public void searchEmployee(int id) {

        if (id <= 0) {
            System.out.println("Invalid employee ID!");
            return;
        }

        Employee employee = employeeDAO.getEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee not found!");
        } else {
            System.out.println(employee);
        }
    }

    // Update employee
    public void updateEmployee(Employee employee) {

        if (employee.getEmployeeId() <= 0) {
            System.out.println("Invalid employee ID!");
            return;
        }

        if (employee.getEmployeeName() == null ||
            employee.getEmployeeName().isBlank()) {

            System.out.println("Employee name is required!");
            return;
        }

        if (employee.getEmail() == null ||
            employee.getEmail().isBlank()) {

            System.out.println("Employee email is required!");
            return;
        }

        if (employee.getDepartment() == null ||
            employee.getDepartment().isBlank()) {

            System.out.println("Department is required!");
            return;
        }

        if (employee.getSalary() <= 0) {
            System.out.println("Salary must be greater than zero!");
            return;
        }

        employeeDAO.updateEmployeeDetails(employee);
    }
}
