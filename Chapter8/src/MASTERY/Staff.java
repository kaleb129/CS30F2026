package MASTERY;



public class Staff extends UEmployee 
{
	private double hourlyPayRate;
	
	public Staff(String fn, String ln, double rate, String x)
	{
		super(fn, ln);
		hourlyPayRate = rate;
	}
	
	public double pay(double hours)
	{
		double payEarned;
		if(hours > 40)
		{
			payEarned = ((hourlyPayRate * 40)+ (hourlyPayRate * 1.5)* (hours - 40));
		}
	
	
	else
	{
		payEarned = hours * hourlyPayRate;
	}
	
	return payEarned;
	}
	public String toString()
	{
		return(super.toString() + ", Cafe Barista" + "Pay Rate: " + hourlyPayRate);
	}
}

