package api;

import Service.CustomerService;
import Service.ReservationService;
import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.Collection;
import java.util.Date;

public class HotelResource {

    private static HotelResource hotelResource;

    private final CustomerService customerService = new CustomerService();
    private final ReservationService reservationService = new ReservationService();

    public void createACustomer(String firstName, String lastName, String email) {
        customerService.addCustomer(email, firstName, lastName);
    }

    public Customer getCustomer(String email) {
        return customerService.getCustomer(email);
    }

    public IRoom getRoom(String roomNumber) {
        return reservationService.getRoom(roomNumber);
    }

    public Reservation bookARoom(String customerEmail,IRoom room, Date checkInDate, Date checkOutDate) {
        Customer customer = customerService.getCustomer(customerEmail);
        return reservationService.reserveRoom(customer, room, checkInDate, checkOutDate);
    }

    public Collection<Reservation> getCustomersReservations(String customerEmail) {
        Customer customer = customerService.getCustomer(customerEmail);
        return reservationService.getCustomersReservation(customer);
    }

    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {

        Collection<IRoom> rooms = reservationService.findRooms(checkIn, checkOut);

        if (rooms.isEmpty()) {

            System.out.println("No rooms available for selected dates.");
            System.out.println("Searching for rooms 7 days later...");

            Date recommendedCheckIn = new Date(checkIn.getTime() + 7L * 24 * 60 * 60 * 1000);

            Date recommendedCheckOut = new Date(checkOut.getTime() + 7L * 24 * 60 * 60 * 1000);

            rooms = reservationService.findRooms(recommendedCheckIn, recommendedCheckOut);
        }

        return rooms;
    }
}
