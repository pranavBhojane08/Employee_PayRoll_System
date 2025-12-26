package Payroll;

import java.io.*;
import java.util.*;
import java.util.stream.*;

public class PayrollSystem {

    private static PayrollSystem instance;
    private Map<Integer, Employee> employees = new HashMap<>();

    private PayrollSystem() {}

    public static PayrollSystem getInstance() {
        if (instance == null)
            instance = new PayrollSystem();
        return instance;
    }

    public void addEmployee(Employee e) {
        employees.put(e.getID(), e);
    }

    public void removeEmployee(int id) throws EmployeeNotFoundException {
        if (!employees.containsKey(id))
            throw new EmployeeNotFoundException("Employee ID " + id + " not found!");

        employees.remove(id);
    }

    public Employee searchEmployee(int id) {
        return employees.get(id);
    }

    public void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees available!");
            return;
        }

        employees.values().stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);
    }

    public void saveToFile() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("D:\\text2.txt"));
        oos.writeObject(employees);
        oos.close();
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("D:\\text2.txt"));
        employees = (Map<Integer, Employee>) ois.readObject();
        ois.close();
    }
}

