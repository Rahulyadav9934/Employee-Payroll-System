package in.rahul;

import java.io.*;
import java.util.*;

public class PayrollManager {
    private static final String FILE_NAME = "payroll.csv";
    private static List<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        loadEmployeesFromFile();

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Employee Payroll Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addEmployee(sc); break;
                case 2: viewAllEmployees(); break;
                case 3: searchEmployee(sc); break;
                case 4: saveEmployeesToFile(); System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    private static void addEmployee(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, dept, salary);
        employees.add(emp);
        System.out.println("Employee added successfully!");
    }

    private static void viewAllEmployees() {
        System.out.println("\nID\tName\tDepartment\tBasic Salary");
        for (Employee emp : employees) {
            System.out.println(emp.getEmpId() + "\t" + emp.getName() + "\t" + emp.getDepartment() + "\t" + emp.getBasicSalary());
        }
    }

    private static void searchEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to search: ");
        String id = sc.nextLine();
        for (Employee emp : employees) {
            if (emp.getEmpId().equalsIgnoreCase(id)) {
                double netSalary = Payroll.calculateNetSalary(emp.getBasicSalary());
                System.out.println("\n--- Salary Slip ---");
                System.out.println("Employee ID: " + emp.getEmpId());
                System.out.println("Name: " + emp.getName());
                System.out.println("Department: " + emp.getDepartment());
                System.out.println("Basic Salary: " + emp.getBasicSalary());
                System.out.println("Net Salary: " + netSalary);
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    private static void saveEmployeesToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                pw.println(emp);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadEmployeesFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    Employee emp = new Employee(data[0], data[1], data[2], Double.parseDouble(data[3]));
                    employees.add(emp);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No existing data found.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}