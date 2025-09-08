import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;

public class ControlTower {

    private List<Runway> runways;
    private List<Gate> gates;
    private Queue<Airplane> landingQueue;
    private Queue<Airplane> takeoffQueue;
    private Queue<Airplane> gateWaitingQueue;

    public ControlTower() {
        this.runways = new ArrayList<>();
        this.gates = new ArrayList<>();
        this.landingQueue = new LinkedList<>();
        this.takeoffQueue = new LinkedList<>();
        this.gateWaitingQueue = new LinkedList<>();
    }
    
    public void addRunway(Runway runway) {
        this.runways.add(runway);
    }
    
    public void addGate(Gate gate) {
        this.gates.add(gate);
    }

    public synchronized boolean requestToLand(Airplane plane) {
        // Add landing priority here if desired, for now it's first-come-first-serve
        for (Runway runway : runways) {
            if (runway.isFree()) {
                System.out.println("ControlTower: Approving landing for " + plane.getFlightNumber());
                runway.assignPlane(plane);
                return true; // Permission granted
            }
        }
        return false; // No free runway, permission denied for now
    }
    
    public synchronized boolean requestToTakeOff(Airplane plane) {
        for (Runway runway : runways) {
            if (runway.isFree()) {
                System.out.println("ControlTower: Approving takeoff for " + plane.getFlightNumber());
                runway.assignPlane(plane);
                return true; // Permission granted
            }
        }
        return false; // No free runway, permission denied for now
    }

    public synchronized void runwayIsClear(Airplane plane) {
        for (Runway runway : runways) {
            if (runway.isOccupiedBy(plane)) {
                runway.releasePlane();
                break;
            }
        }
    }
    
    private void assignGatesToWaitingPlanes() {
        while (!gateWaitingQueue.isEmpty()) {
            Gate availableGate = findAvailableGate();
            if (availableGate != null) {
                Airplane waitingPlane = gateWaitingQueue.poll();
                availableGate.assignPlane(waitingPlane);
                waitingPlane.setAssignedGate(availableGate);
                waitingPlane.arriveAtGate();
                System.out.println("ControlTower: Flight " + waitingPlane.getFlightNumber() + " has been assigned " + availableGate.getName() + " from waiting queue.");
            } else {
                break; // No more gates available, stop trying
            }
        }
    }
    
    private Gate findAvailableGate() {
        for (Gate gate : gates) {
            if (gate.isAvailable()) {
                return gate;
            }
        }
        return null;
    }
}