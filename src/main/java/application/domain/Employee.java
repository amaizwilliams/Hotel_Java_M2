package application.domain;

public class Employee extends Person {

    // ***********************************
    // Attributes
    // ***********************************
    private String position;
    private double salary;



    // ***********************************
    // Constructores
    // ***********************************
    public Employee() {

    }

    public Employee(int id, String name, String lastName, String email, String password, String state, String position, double salary) {
        super(id, name, lastName, email, password, state);
        this.position = position;
        this.salary = salary;
    }



    // ***********************************
    // Getter and Setter
    // ***********************************
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
