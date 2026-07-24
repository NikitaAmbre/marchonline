import java.sql.*;
import java.util.Scanner;

public class EmployeeManagementJDBC {

    static final String URL = "jdbc:mysql://localhost:3306/employee_management";
    static final String USER = "root";
    static final String PASSWORD = "MySql@17";   // Replace with your MySQL password if different

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            int choice;

            do {
                System.out.println("\n===== Employee Management System =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Update Employee");
                System.out.println("3. Delete Employee");
                System.out.println("4. Display Employees");
                System.out.println("5. Exit");
                System.out.print("Enter Choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addEmployee(con, sc);
                        break;

                    case 2:
                        updateEmployee(con, sc);
                        break;

                    case 3:
                        deleteEmployee(con, sc);
                        break;

                    case 4:
                        displayEmployees(con);
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }

    // Add Employee
    static void addEmployee(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, dept);
        ps.setDouble(4, salary);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Employee Added Successfully");
        }

        ps.close();
    }

    // Update Employee
    static void updateEmployee(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setString(2, dept);
        ps.setDouble(3, salary);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Updated Successfully");
        else
            System.out.println("Employee Not Found");

        ps.close();
    }

    // Delete Employee
    static void deleteEmployee(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM employees WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Deleted Successfully");
        else
            System.out.println("Employee Not Found");

        ps.close();
    }

    // Display Employees
    static void displayEmployees(Connection con) throws SQLException {

        String sql = "SELECT * FROM employees";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n---------------------------------------------");
        System.out.println("ID\tName\tDepartment\tSalary");
        System.out.println("---------------------------------------------");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("department") + "\t" +
                    rs.getDouble("salary"));
        }

        rs.close();
        st.close();
    }
}