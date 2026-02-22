package HMS.US_2;

import java.util.Scanner;

public class Guest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while (true){
            System.out.println("1. Room Reservation");
            System.out.println("2. Event Hall Reservation");
            System.out.println("3. SPA Reservation");
            System.out.println("4. View Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your reservation type: ");
            int choice = sc.nextInt();
            if(choice<1 || choice>3){
                System.out.println("Invalid input");
            }
            else {
                System.out.print("Enter your guest ID: ");
                int guestID = sc.nextInt();
                System.out.println("Enter date (format: dd/mm/yy): ");
                String date = sc.next();

                switch (choice){
                    case 1:
                        Reservation r1 = new RoomReservation(guestID,date);
                        r1.addReservation(r1);
                        break;
                    case 2:
                        Reservation r2 = new EventHallReservation(guestID,date);
                        r2.addReservation(r2);
                        break;
                    case 3:
                        Reservation r3 = new SpaReservation(guestID,date);
                        r3.addReservation(r3);
                        break;
                    case 4:
                        Reservation.displayList();
                        return;
                    case 5:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            }

        }
    }
}
