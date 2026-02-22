package HMS.US_1;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GuestData gd = new GuestData();

        while(true){
            System.out.println("1. Add a guest");
            System.out.println("2. View a guest");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            if(choice<1 || choice>3){
                System.out.println("Invalid input");
            }else {
                switch (choice){
                    case 1:
                        gd.addGuest();
                        break;
                    case 2:
                        gd.viewGuests();
                        break;
                    case 3:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            }


        }

    }
}
