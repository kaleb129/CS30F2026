package account;

public class Customer 
{
	private String fName, lName, str, city, province, zip;
	
	public Customer(String fN, String lN, String st, String c, String p, String z) 
	{
		fName = fN;
		lName = lN;
		str = st;
		city = c;
		province = p;
		zip = z;
			
	}
	public String toString() 
	{
        String custString;

        custString = fName + " " + lName + "\n";
        custString += str + "\n";
        custString += city + ", " + province + "  " + zip + "\n";
        return custString;
}
}