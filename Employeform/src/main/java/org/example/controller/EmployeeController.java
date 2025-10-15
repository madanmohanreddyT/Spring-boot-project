//package org.example.Employeeform.controller;
//
//public class EmployeeController {
//
//}


package org.example.controller;

import org.example.entity.Employee;
import org.example.repository.EmployeeRepository;
import org.example.repository.FinancialYearRepository;
import org.example.repository.QuarterRepository;
import org.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private FinancialYearRepository financialYearRepository;

    @Autowired
    private QuarterRepository quarterRepository;

    // 1️⃣ Create Employee with nested FinancialYear and Quarter
    @PostMapping("/add")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = employeeRepository.save(employee);
        return ResponseEntity.ok(savedEmployee);
    }

    // 2️⃣ Get all Employees
    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return ResponseEntity.ok(employees);
    }

    // 3️⃣ Get Employee by ID (with Financial Years and Quarters)
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    // 4️⃣ Delete Employee by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeRepository.deleteById(id);
        return ResponseEntity.ok("Employee deleted successfully with ID: " + id);
    }

    // 5️⃣ Update Employee Details (Basic info only)
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        Employee employee = employeeService.getEmployeeById(id);
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmailAddress(updatedEmployee.getEmailAddress());
        employee.setPan(updatedEmployee.getPan());
        employee.setTan(updatedEmployee.getTan());
        employee.setAddress(updatedEmployee.getAddress());
        Employee saved = employeeRepository.save(employee);
        return ResponseEntity.ok(saved);
    }
}
