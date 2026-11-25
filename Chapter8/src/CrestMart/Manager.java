package CrestMart;

public class Manager extends Employee  
{
	private double yearlySalary;
	
	//constructor
	public Manager(String f, String l, double s)
	{
		super(f, l);
		yearlySalary = s;
	}
	
	public double pay(double weeks)
	{
		double payEarned;
		
		payEarned = yearlySalary/52 * weeks;
		
		return payEarned;
	}

	public String toString() 
	{
		return(super.toString()+ ", Manager" + "Salary: " + yearlySalary);
	}























}
