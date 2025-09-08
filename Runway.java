public class Runway {
    private final String name;
    private Airplane currentPlane;

    public Runway(String name) {
        this.name = name;
        this.currentPlane = null;
        System.out.println(name + " has been created and is free.");
    }

    public boolean isFree() {
        return currentPlane == null;
    }

    public void assignPlane(Airplane plane) {
        this.currentPlane = plane;
        System.out.println("Runway " + this.name + " is now occupied by Flight " + plane.getFlightNumber() + ".");
    }

    public void releasePlane() {
        if (currentPlane != null) {
            System.out.println("Flight " + currentPlane.getFlightNumber() + " is clear of Runway " + this.name + ".");
            this.currentPlane = null;
        }
    }
    public boolean isOccupiedBy(Airplane plane){
      return this.currentPlane == plane;
    }
    
    public String getName() {
        return name;
    }
}
