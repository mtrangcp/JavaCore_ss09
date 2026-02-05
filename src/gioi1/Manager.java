package gioi1;

public class Manager extends Employee{
    private String department;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    public void display(){
        System.out.printf("\nName: %s, Salary: %.2f, Dept: %s", this.getName(), this.getSalary(), this.department);
    }
}
