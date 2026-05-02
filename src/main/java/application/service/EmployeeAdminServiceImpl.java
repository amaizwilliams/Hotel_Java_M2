package application.service;

import application.domain.Employee;
import application.service.outputs.EmployeeAdminService;
import application.service.ports.EmployeeRepositoryPort;

import java.util.List;

public class EmployeeAdminServiceImpl implements EmployeeAdminService {

    private final EmployeeRepositoryPort employeeRepositoryPort;

    public EmployeeAdminServiceImpl(EmployeeRepositoryPort employeeRepositoryPort) {
        this.employeeRepositoryPort = employeeRepositoryPort;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepositoryPort.findAllEmployees();
    }

    @Override
    public void deleteEmployeeById(int id) {
        employeeRepositoryPort.deleteEmployee(id);
    }
}
