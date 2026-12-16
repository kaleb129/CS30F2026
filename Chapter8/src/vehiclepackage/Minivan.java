package vehiclepackage;

class Minivan extends Vehicle 
{
	 private int seatingCapacity;
	 private boolean hasSlidingDoors;
	 private boolean doorsOpen;

	 public Minivan(String make, String model, int year, int seatingCapacity, boolean hasSlidingDoors) 
	 {
	     super(make, model, year);
	     this.seatingCapacity = seatingCapacity;
	     this.hasSlidingDoors = hasSlidingDoors;
	     this.doorsOpen = false;
	 }

	 public void toggleSlidingDoors() 
	 {
	     if (hasSlidingDoors) 
	     {
	         doorsOpen = !doorsOpen;
	         String state = doorsOpen ? "opened" : "closed";
	         System.out.println("Power sliding doors " + state + " on the " + model + ".");
	     } else {
	         System.out.println("This minivan does not have power sliding doors.");
	     }
	 }

	 @Override
	 public void drive() 
	 {
	     if (isRunning) 
	     {
	         if (doorsOpen) 
	         {
	             System.out.println("Warning: Close the sliding doors before driving the " + model + "!");
	         } else {
	             System.out.println("Driving comfortably with up to " + seatingCapacity + " passengers in the " + model + ".");
	         }
	     } else 
	     {
	         System.out.println("Start the minivan's engine first!");
	     }
	 }

	 @Override
	 public String getDetails() 
	 {
	     String doors = hasSlidingDoors ? "Power Sliding Doors" : "Manual Doors";
	     return String.format("Minivan: %d %s %s | Seats: %d | %s", year, make, model, seatingCapacity, doors);
	 }
	}

