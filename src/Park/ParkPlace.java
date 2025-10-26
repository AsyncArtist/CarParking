package Park;

import Vehicle.Vehicle;

public class ParkPlace {
    public int size;
    public Vehicle vehicle;

    public ParkPlace(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Vehicle getVehicle() {
        return this.vehicle;
    }

    public int getSize() {
        return this.size;
    }
}
