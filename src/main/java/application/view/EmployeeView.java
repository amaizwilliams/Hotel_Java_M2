package application.view;

import application.domain.Employee;
import application.service.EmployeeEnumSelector;
import application.service.StateEnumSelector;
import application.service.outputs.EmployeeAdminService;
import application.service.outputs.EmployeeService;
import application.util.FormValidationUtil;

import java.util.List;

public class EmployeeView {

    private final EmployeeService employeeService;
    private final EmployeeAdminService employeeAdminService;

    public EmployeeView(EmployeeService employeeService, EmployeeAdminService employeeAdminService) {
        this.employeeService = employeeService;
        this.employeeAdminService = employeeAdminService;
    }

    public void createEmployee(){
        try {
            int id = FormValidationUtil.validateInt("Ingresa el id del nuevo Empleado:");
            String name = FormValidationUtil.validateString("Ingrese el nombre del Empleado:");
            String lastName = FormValidationUtil.validateString("Ingrese el apellido del Empleado:");
            String email = FormValidationUtil.validateString("Ingrese el correo del Empleado:");
            String password = FormValidationUtil.validateString("Ingrese la contraseña del Empleado:");
            System.out.println("Ingrese el estado del empleado:");
            String state = StateEnumSelector.addState();
            System.out.println("Ingrese el cargo del empleado:");
            String position = EmployeeEnumSelector.employeeAddPosition();
            double salary = FormValidationUtil.validateDouble("Ingrese el salario del Empleado:");

            Employee created = employeeService.createEmployee(id, name, lastName, email, password, state, position, salary);
            System.out.println("Empleado creado: ID " + created.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateEmployee(){
        int id = FormValidationUtil.validateInt("Ingrese el ID del Empleado a actualizar:");

        try {
            Employee currentEmployee = employeeService.getEmployeeById(id)
                    .orElseThrow(() -> new IllegalArgumentException("El empleado no existe."));

            String name = currentEmployee.getName();
            String lastName = currentEmployee.getLastName();
            String email = currentEmployee.getEmail();
            String password = currentEmployee.getPassword();
            String state = currentEmployee.getState();
            String position = currentEmployee.getPosition();
            double salary = currentEmployee.getSalary();

            System.out.println("\nEmpleado actual:\n" +
                    "ID: " + id + "\n" +
                    "Nombre: " + name + "\n" +
                    "Apellido: " + lastName + "\n" +
                    "Correo: " + email + "\n" +
                    "Contraseña: " + password + "\n" +
                    "Estado: " + state + "\n" +
                    "Cargo: " + position + "\n" +
                    "Salario: " + salary);

            int option = FormValidationUtil.validateInt("""
                    1. Nombre
                    2. Apellido
                    3. Correo
                    4. Contraseña
                    5. Estado
                    6. Cargo
                    7. Salario
                    """);
            switch (option){
                case 1:
                    name = FormValidationUtil.validateString("Ingrese el nuevo nombre: ");
                    break;
                case 2:
                    lastName = FormValidationUtil.validateString("Ingrese el nuevo apellido: ");
                    break;
                case 3:
                    email = FormValidationUtil.validateString("Ingrese el nuevo correo: ");
                    break;
                case 4:
                    password = FormValidationUtil.validateString("Ingrese la nueva contraseña: ");
                    break;
                case 5:
                    System.out.println("Ingrese el nuevo estado:");
                    state = StateEnumSelector.addState();
                    break;
                case 6:
                    System.out.println("Ingrese el nuevo cargo:");
                    position = EmployeeEnumSelector.employeeAddPosition();
                    break;
                case 7:
                    salary = FormValidationUtil.validateDouble("Ingrese el nuevo salario:");
                    break;
                default:
                    System.out.println("Seleccione una opción valida.");
            }

            employeeService.updateEmployee(id, name, lastName, email, password, state, position, salary);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void getAllEmployees(){
        List<Employee> employeeList = employeeAdminService.getAllEmployees();

        for (Employee employee : employeeList){
            System.out.println(employee.getId() + " "
            + employee.getName() + " "
            + employee.getLastName() + " "
            + employee.getEmail() + " "
            + employee.getPassword() + " "
            + employee.getState() + " "
            + employee.getPosition() + " "
            + employee.getSalary());
        }
    }

    public void getEmployeeById(){
        try {
            Employee employee = employeeService.getEmployeeById(FormValidationUtil.validateInt("Ingrese el ID del empleado a buscar:"))
                    .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado."));

            System.out.println("\nEmpleado encontrado:\n" +
                    "ID: " + employee.getId() + "\n" +
                    "Nombre: " + employee.getName() + "\n" +
                    "Apellido: " + employee.getLastName() + "\n" +
                    "Correo: " + employee.getEmail() + "\n" +
                    "Contraseña: " + employee.getPassword() + "\n" +
                    "Estado: " + employee.getState() + "\n" +
                    "Cargo: " + employee.getPosition() + "\n" +
                    "Salario: " + employee.getSalary());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteEmployeeById(){
        employeeAdminService.deleteEmployeeById(FormValidationUtil.validateInt("Ingrese el ID del empleado a eliminar:"));
    }

}
