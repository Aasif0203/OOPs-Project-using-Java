import java.util.*;
public class Airport{
  public static void main(String[] args) {
        System.out.println("--- Airport Simulation Started ---");

        ControlTower controlTower = new ControlTower();
        controlTower.addRunway(new Runway("Runway 1"));
        controlTower.addRunway(new Runway("Runway 2"));

        // Two planes at the gate, ready to take off
        Airplane plane1 = new Airplane("UA123", "United Airlines");
        Airplane plane2 = new Airplane("DL456", "Delta Airlines");

        // Two planes in the air, wanting to land
        Airplane plane3 = new Airplane("LH789", "Lufthansa", AirplaneState.IN_AIR);
        Airplane plane4 = new Airplane("BA910", "British Airways", AirplaneState.IN_AIR);

        controlTower.requestToTakeOff(plane1);
        controlTower.requestToTakeOff(plane2);
        
        controlTower.requestToLand(plane3);
        controlTower.requestToLand(plane4);

        // running the Simulation Loop
        System.out.println("\n--- Starting Traffic Management Loop ---");
        try {
            // Run the loop 10 times for a short trial simulation....
            for (int i = 0; i < 10; i++) {
                System.out.println("\n--- Simulation Cycle " + (i + 1) + " ---");
                controlTower.manageTraffic();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n--- Airport Simulation Finished ---");
    }
}