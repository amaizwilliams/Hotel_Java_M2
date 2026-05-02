package application.service.outputs;

import application.domain.Employee;

import java.util.List;

public interface EmployeeAdminService {

    List<Employee> getAllEmployees();
    void deleteEmployeeById(int id);
}
