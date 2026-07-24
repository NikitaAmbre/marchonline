package com.example.employeecrud;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Add Employee
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Display All Employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Display Employee by ID
    public Employee getEmployeeById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Employee
    public Employee updateEmployee(int id, Employee employee) {

        Employee emp = repository.findById(id).orElse(null);

        if (emp != null) {
            emp.setName(employee.getName());
            emp.setDepartment(employee.getDepartment());
            emp.setSalary(employee.getSalary());

            return repository.save(emp);
        }

        return null;
    }

    // Delete Employee
    public String deleteEmployee(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Employee Deleted Successfully";
        }

        return "Employee Not Found";
    }
}