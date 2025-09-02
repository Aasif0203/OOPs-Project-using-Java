import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;

public class ControlTower {

    private List<Runway> runways;
    private Queue<Airplane> landingQueue;
    private Queue<Airplane> takeoffQueue;

    public ControlTower() {
        this.runways = new ArrayList<>();
        this.landingQueue = new LinkedList<>();
        this.takeoffQueue = new LinkedList<>();
    }
    
    public void addRunway(Runway runway) {
        this.runways.add(runway);
    }

    public void requestToLand(Airplane plane) {
        System.out.println("ControlTower: Flight " + plane.getFlightNumber() + " is in the air and requests to land.");
        landingQueue.add(plane);
    }
    
    public void requestToTakeOff(Airplane plane) {
        System.out.println("ControlTower: Flight " + plane.getFlightNumber() + " is at the gate and requests to take off.");
        takeoffQueue.add(plane);
    }

    public void manageTraffic() {
        // First, prioritize planes waiting to land
        if (!landingQueue.isEmpty()) {
            for (Runway runway : runways) {
                if (runway.isFree()) {
        
                    Airplane landingPlane = landingQueue.poll();
                    
                    System.out.println("ControlTower: Flight " + landingPlane.getFlightNumber() + " cleared to land on " + runway.getName() + ".");
                    
                    runway.assignPlane(landingPlane);
                    landingPlane.land();
                    runway.releasePlane(); // This would happen after a delay
                    landingPlane.startTaxiingToGate();
                    landingPlane.arriveAtGate();
                    return; // Handle one plane per cycle to keep it simple
                }
            }
        }
        
        if (!takeoffQueue.isEmpty()) {
            for (Runway runway : runways) {
                if (runway.isFree()) {
                    Airplane takeoffPlane = takeoffQueue.poll();
                    
                    System.out.println("ControlTower: Flight " + takeoffPlane.getFlightNumber() + " cleared for takeoff on " + runway.getName() + ".");

                    runway.assignPlane(takeoffPlane);
                    takeoffPlane.startTaxiingToRunway();
                    takeoffPlane.takeOff();
                    runway.releasePlane(); 
                    return; 
                }
            }
        }
    }
}