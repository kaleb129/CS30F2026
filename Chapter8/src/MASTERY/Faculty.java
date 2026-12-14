package MASTERY;



public class Faculty extends UEmployee  
{
	private double yearlySalary;
	
	//constructor
	public Faculty(String f, String l, double s, String x)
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
		return(super.toString()+ ", Department of Science "  + "Salary: " + yearlySalary);
	}

}























