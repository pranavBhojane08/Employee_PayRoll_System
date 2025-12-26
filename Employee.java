package Payroll;

import java.io.Serializable;

public abstract class Employee implements SalaryCalculatable, Serializable {
    
    private static final long serialVersionUID = 1L;

    protected String name;
    protected int id;
    protected EmployeeType type;

    public Employee(String name, int id, EmployeeType type)
    {
        this.name = name;
        this.id = id;
        this.type = type;
    }

    public int getID() {
        return id;
    }

    // 🔥 REQUIRED for sorting
    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Employee [Name=" + name + ", id=" + id + ", Type=" + type + ", Salary=" + calculateSalary() + "]";
    }
}
