package UI;

import api.HotelResource;
import model.IRoom;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {

    private final HotelResource hotelResource = new HotelResource();

    public void mainMenu(){
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");

            System.out.print("Please select a number: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
//                    System.out.println("Find and reserve a room");
                    scanner.nextLine();

                    try {

                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

                        dateFormat.setLenient(false);

                        System.out.print("Check-in Date (dd/MM/yyyy): ");
                        Date checkInDate = dateFormat.parse(scanner.nextLine());

                        System.out.print("Check-out Date (dd/MM/yyyy): ");
                        Date checkOutDate = dateFormat.parse(scanner.nextLine());

                        Date today = new Date();

                        if (checkInDate.before(today)) {
                            System.out.println("Check-in date must be today / later.");
                            break;
                        }

                        if (!checkOutDate.after(checkInDate)) {
                            System.out.println("Check-out date must be after check-in date.");
                            break;
                        }

                        Collection<IRoom> rooms = hotelResource.findARoom(checkInDate, checkOutDate);

                        if (rooms.isEmpty()) {
                            System.out.println("No rooms available.");
                            break;
                        }

                        System.out.println("Available Rooms:");
                        System.out.println(rooms);

                        System.out.print("Enter Room Number: ");
                        String roomNumber = scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String customerEmail = scanner.nextLine();

                        hotelResource.bookARoom(customerEmail, hotelResource.getRoom(roomNumber), checkInDate, checkOutDate);

                        System.out.println("Reservation created successfully!");

                    } catch (Exception e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case 2:
//                    System.out.println("See my reservations");
                    scanner.nextLine();

                    System.out.println("Enter your email: ");
                    String email =scanner.nextLine();

                    System.out.println(hotelResource.getCustomersReservations(email));
                    break;

                case 3:
//                    System.out.println("Create A Account");
                    scanner.nextLine();

                    System.out.println("First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.println("Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.println("Email: ");
                    String C_email = scanner.nextLine();

                    try {

                        hotelResource.createACustomer(
                                firstName,
                                lastName,
                                C_email
                        );

                        System.out.println(
                                "Account created successfully!"
                        );

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;

                case 4:
                    AdminMenu.adminMenu();
                    break;

                case 5:
                    System.out.println("Thank you for using the Hotel Reservation Application");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
