package Ticket;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import Vehicle.Vehicle;

public class Ticket {
    public Vehicle vehicle;
    public Date entryDate;
    public Date exitDate;
    public double totalPrice;
    public int numberOfTickets;
    public double hourlyPrice;

    public Ticket(Vehicle vehicle, Date entryDate) {
        this.vehicle = vehicle;
        this.entryDate = entryDate;
    }

    public double calculatePrice(double hourlyPrice, Date exitDate) {
        this.exitDate = exitDate;
        this.hourlyPrice = hourlyPrice;
        int numberOfHours = (int)((exitDate.getTime() - this.entryDate.getTime()) / 3600000L);
        this.totalPrice = (double)this.vehicle.size * hourlyPrice * (double)numberOfHours;
        return this.totalPrice;
    }

    public Vehicle getVehicle() {
        return this.vehicle;
    }

    public double getHourlyPrice() {
        return this.hourlyPrice;
    }

    public String getTicketInfo() {
        StringBuilder info = new StringBuilder();
        if (this.exitDate == null) {
            info.append("Ticket Info").append("\n Plate Number: ").append(this.vehicle.plateNumber).append("\n Entry: ").append(this.entryDate);
        } else {
            int numberOfHours = (int)((this.exitDate.getTime() - this.entryDate.getTime()) / 3600000L);
            info.append("Ticket Info").append("\n Plate Number: ").append(this.vehicle.plateNumber).append("\n Size: ").append(this.vehicle.size).append("\n Entry: ").append(this.entryDate).append("\n Exit: ").append(this.exitDate).append("\n Hour: ").append(numberOfHours).append("\n Fee: ").append(this.calculatePrice(this.hourlyPrice, this.exitDate)).append("\n\nSize Info: 1 = Motorcycle, 2 = Car, 3 = Truck\n\n");
        }
        return info.toString();
    }

    public void saveTicketToFile(String basePath) {
        try (FileWriter writer = new FileWriter(basePath, true)) {
            writer.write(this.getTicketInfo() + "\n");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the ticket to file: " + e.getMessage());
        }

    }
}