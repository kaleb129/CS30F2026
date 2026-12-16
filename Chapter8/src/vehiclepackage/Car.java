package vehiclepackage;



class Car extends Vehicle 
{
 private int numDoors;
 private boolean isConvertible;

 public Car(String make, String model, int year, int numDoors, boolean isConvertible) 
 {
     super(make, model, year);
     this.numDoors = numDoors;
     this.isConvertible = isConvertible;
 }

 public void toggleRoof() 
 {
     if (isConvertible) 
     {
         System.out.println("Opening/closing the convertible roof on the " + model + ".");
     } else 
     {
         System.out.println("The " + model + " has a fixed roof.");
     }
 }

 @Override
 public void drive() 
 {
     if (isRunning) 
     {
         System.out.println("Cruising smoothly on the highway in the " + model + ".");
     } else {
         System.out.println("Must start the car's engine first!");
     }
 }

 @Override
 public String getDetails() 
 {
     String roofType = isConvertible ? "Convertible" : "Hardtop";
     return String.format("Car: %d %s %s | %d-door | %s", year, make, model, numDoors, roofType);
 }
}


