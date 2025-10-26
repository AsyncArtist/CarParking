package Vehicle;

public class Vehicle {
    public String plateNumber;
    public int size;

    public Vehicle(String plateNumber, int size) {
        this.plateNumber = plateNumber;
        this.size = size;
    }

    public String getPlateNumber() {
        return this.plateNumber;
    }

    public int getSize() {
        return this.size;
    }

    public String getVehicleInfo() {
        return "Plate number: " + this.plateNumber + "\n Size: " + this.size;
    }
}
