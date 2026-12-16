package vehiclepackage;

abstract class Vehicle 
{
	 protected String make;
	 protected String model;
	 protected int year;
	 protected boolean isRunning;

	 public Vehicle(String make, String model, int year) 
	 {
	     this.make = make;
	     this.model = model;
	     this.year = year;
	     this.isRunning = false;
	 }

	 public void startEngine() 
	 {
	     if (!isRunning) 
	     {
	         isRunning = true;
	         System.out.println("The " + year + " " + make + " " + model + "'s engine started.");
	     } else 
	     {
	         System.out.println("The engine is already running.");
	     }
	 }

	 public void stopEngine() 
	 {
	     if (isRunning) 
	     {
	         isRunning = false;
	         System.out.println("The " + year + " " + make + " " + model + "'s engine stopped.");
	     } else 
	     {
	         System.out.println("The engine is already off.");
	     }
	 }


	 public abstract void drive();
	 public abstract String getDetails();
	}
