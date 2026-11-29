
package com.employee;

public class Test {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // 1. INSERT
        System.out.println("----- INSERT -----");

        Employee employee = new Employee(
            106,
            "Kiran",
            "kiran@gmail.com",
            "Testing",
            35000
        );

        dao.addEmployee(employee);

        // 2. SELECT
        System.out.println("----- SELECT ALL -----");
        dao.getAllEmployees();

        // 3. UPDATE
        System.out.println("----- UPDATE -----");
        dao.updateEmployee(106, 40000);

        // 4. DELETE
        System.out.println("----- DELETE -----");
        dao.deleteEmployee(106);

        // 5. VERIFY DELETE
        System.out.println("----- FINAL RECORDS -----");
        dao.getAllEmployees();
    }
}

