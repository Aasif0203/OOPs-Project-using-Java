public class Gate {
    private final String name;
    private Airplane currentPlane;

    public Gate(String name) {
        this.name = name;
        this.currentPlane = null;
        System.out.println(name + " has been created and is available.");
    }

    public boolean isAvailable() {
        return currentPlane == null;
    }

    public void assignPlane(Airplane plane) {
        this.currentPlane = plane;
        System.out.println("Gate " + this.name + " is now occupied by Flight " + plane.getFlightNumber() + ".");
    }

    public void releasePlane() {
        if (currentPlane != null) {
            System.out.println("Flight " + currentPlane.getFlightNumber() + " has departed from Gate " + this.name + ".");
            this.currentPlane = null;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public Airplane getCurrentPlane() {
        return currentPlane;
    }
}
