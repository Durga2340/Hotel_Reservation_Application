package Service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationService {

    private static ReservationService reservationService;

    private static final Map<String, IRoom> rooms = new HashMap<>();
    private static final List<Reservation> reservations = new ArrayList<>();

    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    public Reservation reserveRoom(Customer c, IRoom r, Date checkIn, Date checkOut) {
        Reservation reservation = new Reservation(c, r, checkIn, checkOut);

        reservations.add(reservation);
        return reservation;
    }

    public Collection<IRoom> findRooms(Date checkIn, Date checkOut) {
        List<IRoom> availableRooms = new ArrayList<>();

        for (IRoom room : rooms.values())
        {
            boolean isAvailable = true;

            for (Reservation reservation : reservations)
            {
                if (reservation.getRoom().equals(room))
                {
                    if (!(checkOut.before(reservation.getCheckInDate()) || checkIn.after(reservation.getCheckOutDate())))
                    {
                        isAvailable = false;
                        break;
                    }
                }
            }
            if (isAvailable)
            {
                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public Collection<Reservation> getCustomersReservation(Customer c) {

        List<Reservation> customerReservations = new ArrayList<>();

        for (Reservation reservation : reservations)
        {
            if (reservation.getCustomer().equals(c))
            {
                customerReservations.add(reservation);
            }
        }

        return customerReservations;
    }

    public void printAllReservation() {

        for (Reservation reservation : reservations)
        {
            System.out.println(reservation);
        }
    }
}