package Test;

import java.util.Calendar;
import java.util.Date;
import Park.CarPark;
import Vehicle.Vehicle;

public class Test {
    public static void test() {
        CarPark carPark = new CarPark(10, (double)5.0F);
        carPark.setCapacity(4);
        Vehicle vehicle1 = new Vehicle("EZ123AB", 4);
        Vehicle vehicle2 = new Vehicle("FP678CD", 2);
        Vehicle vehicle3 = new Vehicle("GD905RM", 1);
        Vehicle vehicle4 = new Vehicle("DA321FD", 2);
        Vehicle vehicle5 = new Vehicle("EE654KL", 4);
        Date date1 = new Date();
        Date date2 = addHour(date1, 1);
        Date date3 = addHour(date1, 2);
        Date date4 = addHour(date1, 3);
        Date date5 = addHour(date1, 4);
        carPark.parkVehicle(vehicle1, date1);
        carPark.parkVehicle(vehicle2, date2);
        carPark.parkVehicle(vehicle3, date3);
        carPark.parkVehicle(vehicle4, date4);
        carPark.parkVehicle(vehicle5, date5);
        carPark.printVehicleList();
        carPark.exitVehicle(vehicle1, date2);
        carPark.exitVehicle(vehicle2, date3);
        carPark.exitVehicle(vehicle3, date4);
        carPark.exitVehicle(vehicle4, date5);
        carPark.printTickets();
    }

    public static Date addHour(Date date, int hour) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(11, hour);
        return calendar.getTime();
    }
}
