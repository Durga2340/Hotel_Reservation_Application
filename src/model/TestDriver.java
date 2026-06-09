package model;

import Service.ReservationService;
import api.HotelResource;

import java.util.Date;

public class TestDriver {

    public static void main(String[] args) {

        HotelResource hotelResource = new HotelResource();
        ReservationService reservationService = new ReservationService();

        // Create a new Customer
        hotelResource.createACustomer("Durga", "Devi", "durga@gmail.com");

        System.out.println("Customer Created!");
        System.out.println();

        // Verify the Customer
        System.out.println(hotelResource.getCustomer("durga@gmail.com"));
        System.out.println();

        // Create a Room
        IRoom room = new Room("101", 1000.0, RoomType.SINGLE);

        // Add a Room
        reservationService.addRoom(room);

        System.out.println("Room Added!");
        System.out.println();

        // to Verify Room
        System.out.println(reservationService.getRoom("101"));
        System.out.println();

        // for Dates
        Date checkIn = new Date();
        Date checkOut = new Date();

        // Create new Reservation
        Reservation reservation = hotelResource.bookARoom("durga@gmail.com", room, checkIn, checkOut);

        System.out.println("Reservation Created:");
        System.out.println();
        System.out.println(reservation);

        // To see Customer Reservations
        System.out.println("\nCustomer Reservations:");
        System.out.println();

        System.out.println(hotelResource.getCustomersReservations("durga@gmail.com"));

        // For All Rooms
        System.out.println("\nAll Rooms:");
        System.out.println();

        System.out.println(reservationService.getAllRooms());

        // For All Reservations
        System.out.println("\nAll Reservations:");
        System.out.println();

        reservationService.printAllReservation();
    }
}