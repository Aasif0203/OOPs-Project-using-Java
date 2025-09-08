
public class Airplane implements Runnable {
    private String flightNumber;
    private String airline;
    private Gate assignedGate;
    private ControlTower controlTower;
    private AirplaneState currentState;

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
                  // Release the gate before taxiing
                  if (assignedGate != null) {
                      controlTower.releaseGate(this);
                  }
                  this.currentState = AirplaneState.TAXIING_TO_RUNWAY;
                  System.out.println("Flight " + flightNumber + " is cleared for takeoff, now taxiing.");
              }
              Thread.sleep(3000); // Wait 3 seconds before asking again
              break;
                
            case TAXIING_TO_RUNWAY:
              System.out.println("Flight " + flightNumber + " is taxiing to runway.");
              Thread.sleep(8000);
              this.currentState = AirplaneState.TAKING_OFF;
              break;
                
            case TAKING_OFF:
              System.out.println("Flight " + flightNumber + " taking off.");
              Thread.sleep(5000);
              this.currentState = AirplaneState.IN_AIR;
              System.out.println("Flight " + flightNumber + " is IN THE AIR.");
              controlTower.runwayIsClear(this);
              // thread ends now for a departing flight
              return; 

            case IN_AIR:
                // This state is for arriving flights
              if (controlTower.requestToLand(this)) {
                  this.currentState = AirplaneState.LANDING;
                  System.out.println("Flight " + flightNumber + " is cleared for landing.");
              }
              Thread.sleep(3000); 
              break;
            
            case LANDING:
              System.out.println("Flight " + flightNumber + " is landing.");
              Thread.sleep(6000);
              this.currentState = AirplaneState.TAXIING_TO_GATE;
              System.out.println("Flight " + flightNumber + " has landed.");
              // IMPORTANT: Release the runway
              controlTower.runwayIsClear(this);
              break;
                
            case TAXIING_TO_GATE:
              System.out.println("Flight " + flightNumber + " is taxiing to gate.");
              Thread.sleep(7000);
              
              // Request gate assignment
              if (controlTower.requestGateAssignment(this)) {
                  this.currentState = AirplaneState.AT_GATE;
                  System.out.println("Flight " + flightNumber + " has arrived at gate " + assignedGate.getName() + ".");
                  // The thread can end now for an arriving flight
                  return;
              } else {
                  System.out.println("Flight " + flightNumber + " is waiting for an available gate.");
                  Thread.sleep(3000); // Wait before trying again
              }
              break; 
          }
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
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