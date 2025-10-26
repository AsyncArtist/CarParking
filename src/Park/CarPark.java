package Park;

import java.util.Date;
import Ticket.Ticket;
import Vehicle.Vehicle;

public class CarPark {
    public int capacity;
    public ParkPlace[] parkPlaceArray;
    public Ticket[] ticketArray;
    public double hourlyPrice;

    public CarPark(int capacity, double hourlyPrice) {
        this.capacity = capacity;
        this.hourlyPrice = hourlyPrice;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean checkCapacity() {
        if (this.capacity == 0) {
            System.out.println("Car park is full!");
            return false;
        } else {
            return true;
        }
    }

    public Ticket parkVehicle(Vehicle vehicle, Date entryDate) {
        if (this.checkCapacity()) {
            if (this.parkPlaceArray == null) {
                this.parkPlaceArray = new ParkPlace[this.capacity];
                this.ticketArray = new Ticket[this.capacity];
            }

            for(int i = 0; i < this.parkPlaceArray.length; ++i) {
                if (this.parkPlaceArray[i] == null) {
                    this.parkPlaceArray[i] = new ParkPlace(vehicle);
                    this.ticketArray[i] = new Ticket(vehicle, entryDate);
                    --this.capacity;
                    System.out.println("The vehicle with " + vehicle.plateNumber + " plate number is parked.");
                    return this.ticketArray[i];
                }
            }
        }

        return null;
    }

    public Ticket exitVehicle(Vehicle vehicle, Date exitDate) {
        for(int i = 0; i < this.parkPlaceArray.length; ++i) {
            if (this.parkPlaceArray[i] != null && this.parkPlaceArray[i].vehicle.plateNumber.equals(vehicle.plateNumber)) {
                this.ticketArray[i].calculatePrice(this.hourlyPrice, exitDate);
                System.out.println("The price for vehicle with " + vehicle.plateNumber + " plate number is: " + this.ticketArray[i].totalPrice + " TLs");
                this.parkPlaceArray[i] = null;
                ++this.capacity;
                return this.ticketArray[i];
            }
        }

        return null;
    }

    public double getTotalIncome() {
        double totalIncome = (double)0.0F;

        for(Ticket ticket : this.ticketArray) {
            totalIncome += ticket.totalPrice;
        }

        return totalIncome;
    }

    public void printVehicleList() {
        System.out.println("\nVEHICLE LIST\n------------");

        for(int i = 0; i < this.parkPlaceArray.length; ++i) {
            System.out.println(this.parkPlaceArray[i].vehicle.getVehicleInfo());
        }

        System.out.println("------------");
    }

    public void printTickets() {
        System.out.println("\nTICKETS\n--------");

        for(Ticket ticket : this.ticketArray) {
            System.out.println(ticket.getTicketInfo());
            ticket.saveTicketToFile("Tickets/ticket.txt");
        }

        System.out.println("------------");
    }
}