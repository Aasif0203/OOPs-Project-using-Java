
public class Airport{
  public static void main(String[] args) {
        System.out.println("--- Airport Simulation with Concurrency Started ---");
        System.out.println();

        ControlTower controlTower = new ControlTower();
        controlTower.addRunway(new Runway("R1"));
        controlTower.addRunway(new Runway("R2"));
        
        // Add gates to the control tower
        controlTower.addGate(new Gate("G1"));
        controlTower.addGate(new Gate("G2"));
        controlTower.addGate(new Gate("G3"));

        // Create departing planes and assign them gates
        Airplane plane1 = new Airplane("UA123", "United", controlTower, AirplaneState.AT_GATE);
        Airplane plane2 = new Airplane("DL456", "Delta", controlTower, AirplaneState.AT_GATE);
        
        // Assign gates to departing planes
        controlTower.requestGateAssignment(plane1);
        controlTower.requestGateAssignment(plane2);
        
        // Create arriving planes
        Airplane plane3 = new Airplane("LH789", "Lufthansa", controlTower, AirplaneState.IN_AIR);
        Airplane plane4 = new Airplane("BA910", "British Airways", controlTower, AirplaneState.IN_AIR);

        // Start each airplane's thread
        new Thread(plane1).start();
        new Thread(plane2).start();
        new Thread(plane3).start();
        new Thread(plane4).start();
        
    }
}