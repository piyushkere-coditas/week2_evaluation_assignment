package HMS.US_3;

import java.util.Scanner;

public class Administrator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BaseRoom selectedRoom = null;

        System.out.println("Select the room type");
        System.out.println("1. Standard Room");
        System.out.println("2. Deluxe Room");
        System.out.println("3. Suite Room");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();
        if (choice<1 || choice>3){
            System.out.println("Invalid input");
        }
        else{
            switch (choice) {
                case 1:
                    selectedRoom = new StandardRoom();
                    break;
                case 2:
                    selectedRoom = new DeluxeRoom();
                    break;
                case 3:
                    selectedRoom = new SuiteRoom();
                    break;
                default:
                    System.out.println("Invalid input");
                    return;
            }
        }

        selectedRoom.setRoom();
        selectedRoom.showAll();

        System.out.print("\nEnter room name to book: ");
        String roomName = sc.next();

        try {
            selectedRoom.bookRoom(roomName);
        } catch (RoomNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nUpdated Room Status:");
        selectedRoom.showAll();
    }
}