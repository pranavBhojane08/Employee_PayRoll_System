package Payroll;

public class FullTimeEmployee extends Employee
{
    private double monthlySalary;
    
    public FullTimeEmployee(String name, int id, double monthlySalary )
    {
    	super(name, id , EmployeeType.FULL_TIME);
    	this.monthlySalary=monthlySalary;
    }
    
    @Override
    public double calculateSalary()
    {
    	return monthlySalary;
    }
}
