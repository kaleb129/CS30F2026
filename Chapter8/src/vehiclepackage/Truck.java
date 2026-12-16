package vehiclepackage;

class Truck extends Vehicle 
{
	 private double bedLengthFt;
	 private int towingCapacityLbs;
	 private int cargoWeight;

	 public Truck(String make, String model, int year, double bedLengthFt, int towingCapacityLbs) 
	 {
	     super(make, model, year);
	     this.bedLengthFt = bedLengthFt;
	     this.towingCapacityLbs = towingCapacityLbs;
	     this.cargoWeight = 0;
	 }

	 public void loadCargo(int weightLbs) 
	 {
	     this.cargoWeight += weightLbs;
	     System.out.printf("Loaded %d lbs into the %.1fft bed. Total cargo: %d lbs.%n", 
	                       weightLbs, bedLengthFt, cargoWeight);
	 }

	 @Override
	 public void drive() 
	 {
	     if (isRunning) 
	     {
	         System.out.println("Hauling " + cargoWeight + " lbs of cargo in the " + model + " truck.");
	     } else 
	     {
	         System.out.println("Start the truck's engine first!");
	     }
	 }

	 @Override
	 public String getDetails() 
	 {
	     return String.format("Truck: %d %s %s | Bed: %.1f ft | Max Tow: %d lbs", 
	                          year, make, model, bedLengthFt, towingCapacityLbs);
	 }
	}
