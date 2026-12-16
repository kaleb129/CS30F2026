package MASTERY;

import java.text.NumberFormat;
import java.util.Scanner;

public class University 
{
	
	public static void payEmployee(UEmployee emp, double payArg)
	{
		NumberFormat money = NumberFormat.getCurrencyInstance();
		
		double pay;
		
		System.out.println(emp); //print employee object
		
		pay = emp.pay(payArg);
		
		System.out.println(money.format(pay));
	}

	public static void main(String[] args) 
	{
		Faculty emp1 = new Faculty("Kaleb", "Nieboer", 78000, "Science");
		Staff emp2 = new Staff("Taj", "Sood", 30.0, "Cafe");
		
		Scanner input = new Scanner(System.in);
		
		String action;
		int empNum;
		double payArg;
		UEmployee emp = emp1;
		
		do
		{
			System.out.println("\n (E)mployee \\ (P)ay \\ (q)uit");
			System.out.println("Enter choice: ");
			action = input.next();
			
			if(!action.equalsIgnoreCase("q"))
			{
				System.out.println("Enter employee number (1 or 2)");
				empNum = input.nextInt();
				
				switch(empNum) 
				{
					case 1: emp = emp1; break;
					case 2: emp = emp2; break;
				}
				
				if(action.equalsIgnoreCase("E"))
				{
					System.out.println(emp);
				}
				else if(action.equalsIgnoreCase("P"));
				{
					System.out.println("Enter the hours for" +" Science OR pay period for Cafe Worker ");
					
					payArg = input.nextDouble();
					
					payEmployee(emp, payArg);
				}
			}
		
		
		
		}while(!action.equalsIgnoreCase("q"));
		
		

	}

}
/* (E)mployee \ (P)ay \ (q)uit
Enter choice: 
E
Enter employee number (1 or 2)
1
Kaleb Nieboer, Department of Science Salary: 78000.0
Enter the hours for Science OR pay period for Arts 
100
Kaleb Nieboer, Department of Science Salary: 78000.0
$150,000.00

 * 
 */




