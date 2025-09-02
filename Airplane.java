
public class Airplane {
    private String flightNumber;
    private String airline;

    private AirplaneState currentState;

    // Constructor
    public Airplane(String flightNumber, String airline) {
        this(flightNumber, airline, AirplaneState.AT_GATE);
    }

    public Airplane(String flightNumber, String airline, AirplaneState initialState) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.currentState = initialState;
        System.out.println("Flight " + flightNumber + " (" + airline + ") created with state: " + initialState);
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
}