import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("--------------------------------");
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Salary      : " + salary);
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> employees = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        if (employees.containsKey(id))
                            throw new Exception("Employee ID already exists!");

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        employees.put(id, new Employee(id, name, dept, salary));

                        System.out.println("Employee Added Successfully.");
                        break;

                    case 2:
                        System.out.print("Enter Employee ID to Update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        if (!employees.containsKey(updateId))
                            throw new Exception("Employee Not Found!");

                        Employee emp = employees.get(updateId);

                        System.out.print("Enter New Name: ");
                        emp.name = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        emp.department = sc.nextLine();

                        System.out.print("Enter New Salary: ");
                        emp.salary = sc.nextDouble();

                        System.out.println("Employee Updated Successfully.");
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to Delete: ");
                        int deleteId = sc.nextInt();

                        if (employees.remove(deleteId) == null)
                            throw new Exception("Employee Not Found!");

                        System.out.println("Employee Deleted Successfully.");
                        break;

                    case 4:
                        if (employees.isEmpty()) {
                            System.out.println("No Employee Records Found.");
                        } else {
                            for (Employee e : employees.values()) {
                                e.display();
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Enter Employee ID to Search: ");
                        int searchId = sc.nextInt();

                        if (!employees.containsKey(searchId))
                            throw new Exception("Employee Not Found!");

                        employees.get(searchId).display();
                        break;

                    case 6:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");

                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 6);

        sc.close();
    }
}