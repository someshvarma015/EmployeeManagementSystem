
package com.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class EmployeeDAO {


	// Search employee by ID
	public Employee getEmployeeById(int id) {

	    String sql = "SELECT * FROM employees WHERE employee_id = ?";

	    try (Connection con = DBConnection.getConnection()) {

	        if (con == null) {
	            return null;
	        }

	        try (PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, id);

	            try (ResultSet rs = ps.executeQuery()) {

	                if (rs.next()) {

	                    Employee employee = new Employee(
	                        rs.getInt("employee_id"),
	                        rs.getString("employee_name"),
	                        rs.getString("email"),
	                        rs.getString("department"),
	                        rs.getDouble("salary")
	                    );

	                    return employee;
	                }
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}


	// Update all employee details
	public void updateEmployeeDetails(Employee employee) {

	    String sql = "UPDATE employees SET employee_name = ?, email = ?, department = ?, salary = ? WHERE employee_id = ?";

	    try (Connection con = DBConnection.getConnection()) {

	        if (con == null) {
	            return;
	        }

	        try (PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, employee.getEmployeeName());
	            ps.setString(2, employee.getEmail());
	            ps.setString(3, employee.getDepartment());
	            ps.setDouble(4, employee.getSalary());
	            ps.setInt(5, employee.getEmployeeId());

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Employee updated successfully!");
	            } else {
	                System.out.println("Employee not found!");
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

public void addEmployee(Employee employee) {

    String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employee.getEmployeeId());
            ps.setString(2, employee.getEmployeeName());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getDepartment());
            ps.setDouble(5, employee.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee added successfully!");
            }
        }

    } catch (SQLIntegrityConstraintViolationException e) {

        System.out.println("Employee ID already exists!");

    } catch (SQLException e) {

        e.printStackTrace();
    }
}

    

    public void getAllEmployees() {

        String sql = "SELECT * FROM employees";

        try (
            Connection con = DBConnection.getConnection()
        ) {

            if (con == null) {
                System.out.println("Database connection unavailable!");
                return;
            }

            try (
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
            ) {

                while (rs.next()) {

                    System.out.println("Employee ID: "
                            + rs.getInt("employee_id"));

                    System.out.println("Name: "
                            + rs.getString("employee_name"));

                    System.out.println("Email: "
                            + rs.getString("email"));

                    System.out.println("Department: "
                            + rs.getString("department"));

                    System.out.println("Salary: "
                            + rs.getDouble("salary"));

                    System.out.println("---------------------");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateEmployee(int id, double newSalary) {

        String sql = "UPDATE employees SET salary = ? "
                + "WHERE employee_id = ?";

        try (
            Connection con = DBConnection.getConnection()
        ) {

            if (con == null) {
                System.out.println("Database connection unavailable!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, newSalary);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee updated successfully!");
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (
            Connection con = DBConnection.getConnection()
        ) {

            if (con == null) {
                System.out.println("Database connection unavailable!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee deleted successfully!");
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
