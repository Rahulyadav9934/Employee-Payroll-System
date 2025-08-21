package in.rahul;

public class Employee {
    private String empId;
    private String name;
    private String department;
    private double basicSalary;

    public Employee(String empId, String name, String department, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
    }

    // Getters
    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getBasicSalary() { return basicSalary; }

    @Override
    public String toString() {
        return empId + "," + name + "," + department + "," + basicSalary;
    }
}
