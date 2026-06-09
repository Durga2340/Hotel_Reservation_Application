package UI;

import api.AdminResource;
import model.FreeRoom;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private static final AdminResource adminResource = new AdminResource();

    public static void adminMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nAdmin Menu");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");

            System.out.print("Please select a number: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(adminResource.getAllCustomers());
                    break;

                case 2:
                    System.out.println(adminResource.getAllRooms());
                    break;

                case 3:
                    adminResource.displayAllReservations();
                    break;

                case 4:
//                    System.out.println("Add a Room");
                    scanner.nextLine();

                    System.out.print("Room Number: ");
                    String roomNumber = scanner.nextLine();

                    if (roomNumber.trim().isEmpty()) {
                        System.out.println("Room number cannot be empty!");
                        break;
                    }
                    
                    boolean roomExists = false;

                    for (IRoom room : adminResource.getAllRooms()) {
                        if (room.getRoomNumber().equals(roomNumber)) {
                            roomExists = true;
                            break;
                        }
                    }

                    if (roomExists) {
                        System.out.println("Room number already exists!");
                        break;
                    }

                    System.out.print("Room Price: ");
                    double roomPrice = scanner.nextDouble();

                    if (roomPrice < 0) {
                        System.out.println("Price cannot be negative!");
                        break;
                    }

                    System.out.print("Room Type (1 for SINGLE, 2 for DOUBLE): ");
                    int roomTypeChoice = scanner.nextInt();

                    List<IRoom> rooms = getIRooms(roomTypeChoice, roomNumber, roomPrice);
                    if (!rooms.isEmpty()) {
                        adminResource.addRoom(rooms);
                        System.out.println("Room added successfully!");
                    }
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid option");

            }
        }
    }

    private static List<IRoom> getIRooms(int roomTypeChoice, String roomNumber, double roomPrice) {
        RoomType roomType;

        if (roomTypeChoice == 1) {
            roomType = RoomType.SINGLE;
        } else if (roomTypeChoice == 2) {
            roomType = RoomType.DOUBLE;
        } else {
            System.out.println("Invalid room type!");
            return new ArrayList<>();
        }

        IRoom room;

        if (roomPrice == 0) {
            room = new FreeRoom(roomNumber, roomType);
        } else {
            room = new Room(roomNumber, roomPrice, roomType);
        }

        List<IRoom> rooms = new ArrayList<>();
        rooms.add(room);
        return rooms;
    }
}
