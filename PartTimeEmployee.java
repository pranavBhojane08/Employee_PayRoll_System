package Payroll;

public class PartTimeEmployee extends Employee
{
    private int hours;
    private  double rate;
    
    public PartTimeEmployee(String name,int id, int hours, double rate)
    {
    	super(name, id,EmployeeType.PART_TIME);
    	this.hours=hours;
    	this.rate=rate;
    }
    
    @Override
    public double calculateSalary()
    {
    	return hours*rate;
    }
    
    
}
