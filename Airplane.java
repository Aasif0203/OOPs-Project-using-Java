
public class Airplane implements Runnable {
    private String flightNumber;
    private String airline;
    private Gate assignedGate;
    private ControlTower controlTower;
    private AirplaneState currentState;

    // Constructor
    public Airplane(String flightNumber, String airline, ControlTower controlTower) {
        this(flightNumber, airline, controlTower, AirplaneState.AT_GATE);
    }

    public Airplane(String flightNumber, String airline, ControlTower controlTower, AirplaneState initialState) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.controlTower = controlTower;
        this.currentState = initialState;
        System.out.println("Flight " + flightNumber + " (" + airline + ") created with state: " + initialState);
    }
    @Override
    public void run() {
      try {
        // The plane's main lifecycle loop
        while (true) {
          switch (currentState) {
            case AT_GATE:
              // Request takeoff and wait until cleared
              if (controlTower.requestToTakeOff(this)) {
                  // The Control Tower has given permission
                  this.currentState = AirplaneState.TAXIING_TO_RUNWAY;
                  System.out.println("Flight " + flightNumber + " is cleared for takeoff, now taxiing.");
              }
              Thread.sleep(3000); // Wait 3 seconds before asking again
              break;
                
            case TAXIING_TO_RUNWAY:
              System.out.println("Flight " + flightNumber + " is taxiing to runway (8 seconds).");
              Thread.sleep(8000);
              this.currentState = AirplaneState.TAKING_OFF;
              break;
                
            case TAKING_OFF:
              System.out.println("Flight " + flightNumber + " taking off (5 seconds).");
              Thread.sleep(5000);
              this.currentState = AirplaneState.IN_AIR;
              System.out.println("Flight " + flightNumber + " is IN THE AIR.");
              // IMPORTANT: Release the runway
              controlTower.runwayIsClear(this);
              // The thread can end now for a departing flight
              return; 

            case IN_AIR:
                // This state is for arriving flights
              if (controlTower.requestToLand(this)) {
                  this.currentState = AirplaneState.LANDING;
                  System.out.println("Flight " + flightNumber + " is cleared for landing.");
              }
              Thread.sleep(3000); // Wait 3 seconds before asking again
              break;
            
            case LANDING:
              System.out.println("Flight " + flightNumber + " is landing (6 seconds).");
              Thread.sleep(6000);
              this.currentState = AirplaneState.TAXIING_TO_GATE;
              System.out.println("Flight " + flightNumber + " has landed.");
              // IMPORTANT: Release the runway
              controlTower.runwayIsClear(this);
              break;
                
            case TAXIING_TO_GATE:
              System.out.println("Flight " + flightNumber + " is taxiing to gate (7 seconds).");
              Thread.sleep(7000);
              this.currentState = AirplaneState.AT_GATE;
              System.out.println("Flight " + flightNumber + " has arrived at the gate.");
              // The thread can end now for an arriving flight
              return; 
          }
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
  }
    // Actions
    public void startTaxiingToRunway() {
      if (currentState == AirplaneState.AT_GATE) {
        this.currentState = AirplaneState.TAXIING_TO_RUNWAY;
        System.out.println("Flight " + flightNumber + " is taxiing to the runway.");
      }
    }

    public void takeOff() {
      if (currentState == AirplaneState.TAXIING_TO_RUNWAY) {
        this.currentState = AirplaneState.IN_AIR; // Simplified for now
        System.out.println("Flight " + flightNumber + " has taken off and is in the air.");
      }
    }

    public void land() {
      if (currentState == AirplaneState.IN_AIR) {
        this.currentState = AirplaneState.LANDING;
        System.out.println("Flight " + flightNumber + " is landing.");
      }
    }
    
    public void startTaxiingToGate() {
      if (currentState == AirplaneState.LANDING) {
        this.currentState = AirplaneState.TAXIING_TO_GATE;
        System.out.println("Flight " + flightNumber + " is taxiing to the gate.");
      }
    }

    public void arriveAtGate() {
      if (currentState == AirplaneState.TAXIING_TO_GATE) {
        this.currentState = AirplaneState.AT_GATE;
        System.out.println("Flight " + flightNumber + " has arrived at the gate.");
      }
    }
    
    public AirplaneState getCurrentState() {
      return currentState;
    }
    
    public String getFlightNumber() {
      return flightNumber;
    }
    
    public void setAssignedGate(Gate gate) {
      this.assignedGate = gate;
    }
    
    public Gate getAssignedGate() {
      return assignedGate;
    }
}