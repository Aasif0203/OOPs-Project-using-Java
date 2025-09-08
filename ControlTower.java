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
        // Check if plane is already in landing queue
        if (landingQueue.contains(plane)) {
            // Check if runway is now available for this queued plane
            for (Runway runway : runways) {
                if (runway.isFree()) {
                    landingQueue.remove(plane);
                    System.out.println("ControlTower: Approving landing for queued flight " + plane.getFlightNumber());
                    runway.assignPlane(plane);
                    return true;
                }
            }
            return false; // Still waiting in queue
        }
        
        for (Runway runway : runways) {
            if (runway.isFree()) {
                System.out.println("ControlTower: Approving immediate landing for " + plane.getFlightNumber());
                runway.assignPlane(plane);
                return true;
            }
        }
        
        if (!landingQueue.contains(plane)) {
            landingQueue.add(plane);
            System.out.println("ControlTower: Flight " + plane.getFlightNumber() + " added to landing queue (position " + landingQueue.size() + ")");
        }
        return false;
    }
    
    public synchronized boolean requestToTakeOff(Airplane plane) {
        if (takeoffQueue.contains(plane)) {
            // Check if runway is available and no landing planes 
            if (landingQueue.isEmpty()) {
                for (Runway runway : runways) {
                    if (runway.isFree()) {
                        takeoffQueue.remove(plane);
                        System.out.println("ControlTower: Approving takeoff for queued flight " + plane.getFlightNumber());
                        runway.assignPlane(plane);
                        return true;
                    }
                }
            }
            return false; 
        }
        
        if (landingQueue.isEmpty()) {
            for (Runway runway : runways) {
                if (runway.isFree()) {
                    System.out.println("ControlTower: Approving immediate takeoff for " + plane.getFlightNumber());
                    runway.assignPlane(plane);
                    return true;
                }
            }
        }
        
        if (!takeoffQueue.contains(plane)) {
            takeoffQueue.add(plane);
            System.out.println("ControlTower: Flight " + plane.getFlightNumber() + " added to takeoff queue (position " + takeoffQueue.size() + ")");
        }
        return false;
    }

    public synchronized void runwayIsClear(Airplane plane) {
        for (Runway runway : runways) {
            if (runway.isOccupiedBy(plane)) {
                runway.releasePlane();
                
                if (!landingQueue.isEmpty()) {
                    Airplane waitingLandingPlane = landingQueue.peek();
                    System.out.println("ControlTower: Runway free - processing landing queue for " + waitingLandingPlane.getFlightNumber());
                } else if (!takeoffQueue.isEmpty()) {
                    Airplane waitingTakeoffPlane = takeoffQueue.peek();
                    System.out.println("ControlTower: Runway free - processing takeoff queue for " + waitingTakeoffPlane.getFlightNumber());
                }
                break;
            }
        }
    }
    
    public synchronized boolean requestGateAssignment(Airplane plane) {
        Gate availableGate = findAvailableGate();
        if (availableGate != null) {
            availableGate.assignPlane(plane);
            plane.setAssignedGate(availableGate);
            System.out.println("ControlTower: Assigned gate " + availableGate.getName() + " to flight " + plane.getFlightNumber());
            return true;
        } else {
            // Add to gate waiting queue
            if (!gateWaitingQueue.contains(plane)) {
                gateWaitingQueue.offer(plane);
                System.out.println("ControlTower: Flight " + plane.getFlightNumber() + " added to gate waiting queue (position " + gateWaitingQueue.size() + ")");
            }
            return false;
        }
    }
    
    public synchronized void releaseGate(Airplane plane) {
        if (plane.getAssignedGate() != null) {
            plane.getAssignedGate().releasePlane();
            plane.setAssignedGate(null);
            
            // Process gate waiting queue
            if (!gateWaitingQueue.isEmpty()) {
                Airplane waitingPlane = gateWaitingQueue.poll();
                requestGateAssignment(waitingPlane);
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