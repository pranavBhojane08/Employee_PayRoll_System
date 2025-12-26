package Payroll;


import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static PayrollSystem system = PayrollSystem.getInstance();

    public static void main(String[] args) {

        // Login first
        LoginSystem login = new LoginSystem();
        if (!login.authenticate()) return;

        int choice;

        do {
            System.out.println("\n====== PAYROLL MENU ======");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Search Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Save Data");
            System.out.println("6. Load Data");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> removeEmployee();
                case 3 -> searchEmployee();
                case 4 -> system.displayEmployees();
                case 5 -> saveData();
                case 6 -> loadData();
                case 7 -> System.out.println("Thank you for using Payroll System!");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
    }

    // ========== ADD EMPLOYEE ==========
    public static void addEmployee() {
        System.out.println("\nSelect Employee Type:");
        System.out.println("1. Full Time");
        System.out.println("2. Part Time");
        System.out.println("3. Intern");

        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        switch (type) {
            case 1 -> {
                System.out.print("Enter Monthly Salary: ");
                double salary = sc.nextDouble();
                system.addEmployee(new FullTimeEmployee(name, id, salary));
            }
            case 2 -> {
                System.out.print("Enter Hours Worked: ");
                int hours = sc.nextInt();
                System.out.print("Enter Hourly Rate: ");
                double rate = sc.nextDouble();
                system.addEmployee(new PartTimeEmployee(name, id, hours, rate));
            }
            case 3 -> {
                System.out.print("Enter Stipend: ");
                double stipend = sc.nextDouble();
                system.addEmployee(new Intern(name, id, stipend));
            }
            default -> System.out.println("Invalid type!");
        }

        System.out.println("Employee Added Successfully!");
    }

    // ========== REMOVE ==========
    public static void removeEmployee() {
        System.out.print("Enter Employee ID to Remove: ");
        int id = sc.nextInt();

        try {
            system.removeEmployee(id);
            System.out.println("Employee Removed Successfully!");
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ========== SEARCH ==========
    public static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee e = system.searchEmployee(id);

        if (e != null)
            System.out.println(e);
        else
            System.out.println("Employee Not Found!");
    }

    // ========== SAVE ==========
    public static void saveData() {
        try {
            system.saveToFile();
            System.out.println("Data Saved Successfully!");
        } catch (Exception e) {
            System.out.println("Error Saving Data: " + e.getMessage());
        }
    }

    // ========== LOAD ==========
    public static void loadData() {
        try {
            system.loadFromFile();
            System.out.println("Data Loaded Successfully!");
        } catch (Exception e) {
            System.out.println("Error Loading Data: " + e.getMessage());
        }
    }
}