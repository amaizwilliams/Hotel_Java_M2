package application.repository;

import application.domain.Employee;
import application.domain.enums.EmployeeEnums;
import application.domain.enums.State;
import application.service.ports.EmployeeRepositoryPort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EmployeeRepository implements EmployeeRepositoryPort {

    List<Employee> employees = new ArrayList<>(
            Arrays.asList(
                    new Employee(1, "Juan", "Perez", "pjuan@gmai.com", "123456", State.ACTIVO.getDescription(), EmployeeEnums.GERENTE.getDescription(), 2200000),
                    new Employee(2, "Maria", "De los Angeles", "angelesmaria@gmai.com", "87654321", State.ACTIVO.getDescription(), EmployeeEnums.RECEPCIONISTA.getDescription(), 1750000),
                    new Employee(3, "Alejandra", "Gomez","galejandra@gmail.com", "098765", State.ACTIVO.getDescription(), EmployeeEnums.CAMARERA.getDescription(), 1750000)
            )
    );

    @Override
    public Employee saveEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    @Override
    public Employee updateEmployee(int id, Employee employee) {
        for (int i=0; i<employees.size(); i++){
            if (employees.get(i).getId() == id){
                employees.set(i, employee);
                return employee;
            }
        }
        throw new IllegalArgumentException("Empleado con ID " + id + " no existe.");
    }

    @Override
    public Optional<Employee> findEmployeeById(int id) {
        for (Employee employee : employees){
            if (employee.getId() == id){
                return Optional.of(employee);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Employee> findAllEmployees() {
        return employees;
    }

    @Override
    public void deleteEmployee(int id) {
        for (Employee employee : employees){
            if (employee.getId() == id){
                employees.remove(employee);
                System.out.println("Empleado con ID " + id + " ha sido eliminado.");
                return;
            }
        }
        System.out.println("Empleado con ID " + id + " no encontrado.");
    }
}
