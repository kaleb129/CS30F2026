package vehiclepackage;

//Client Code to Test the Classes
public class Main 
{
public static void main(String[] args) 
{

   

 
   Car myCar = new Car("Mazda", "MX-5 Miata", 2008, 2, true);
   Truck myTruck = new Truck("Ford", "F-150", 2017, 6.5, 13000);
   Minivan myMinivan = new Minivan("Honda", "Odyssey", 2025, 8, true);

   Vehicle[] fleet = { myCar, myTruck, myMinivan };

   System.out.println("--- Fleet Overview ---");
   for (Vehicle vehicle : fleet) {
       System.out.println(vehicle.getDetails());
   }

   System.out.println("\n--- Testing Specific & Inherited Actions ---");
   // Test Car
   myCar.startEngine();
   myCar.toggleRoof();
   myCar.drive();
   myCar.stopEngine();
   System.out.println();

   // Test Truck
   myTruck.loadCargo(1200);
   myTruck.startEngine();
   myTruck.drive();
   System.out.println();

   // Test Minivan
   myMinivan.startEngine();
   myMinivan.toggleSlidingDoors();
   myMinivan.drive(); 
   myMinivan.toggleSlidingDoors();
   myMinivan.drive(); 
}
}

/*
 * --- Fleet Overview ---
Car: 2008 Mazda MX-5 Miata | 2-door | Convertible
Truck: 2017 Ford F-150 | Bed: 6.5 ft | Max Tow: 13000 lbs
Minivan: 2025 Honda Odyssey | Seats: 8 | Power Sliding Doors

--- Testing Specific & Inherited Actions ---
The 2008 Mazda MX-5 Miata's engine started.
Opening/closing the convertible roof on the MX-5 Miata.
Cruising smoothly on the highway in the MX-5 Miata.
The 2008 Mazda MX-5 Miata's engine stopped.

Loaded 1200 lbs into the 6.5ft bed. Total cargo: 1200 lbs.
The 2017 Ford F-150's engine started.
Hauling 1200 lbs of cargo in the F-150 truck.

The 2025 Honda Odyssey's engine started.
Power sliding doors opened on the Odyssey.
Warning: Close the sliding doors before driving the Odyssey!
Power sliding doors closed on the Odyssey.
Driving comfortably with up to 8 passengers in the Odyssey. 

 */



