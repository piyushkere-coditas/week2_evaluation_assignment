package HMS.US_1;

import java.util.ArrayList;
import java.util.Scanner;

class InvalidGuestException extends Exception{
    InvalidGuestException(String message){
        super(message);
    }
}


public class GuestData {
    Scanner sc = new Scanner(System.in);
    ArrayList<Guest> guestList = new ArrayList<>();

    void addGuest(){
        try{
            System.out.print("Enter the GuestID: ");
            int id = sc.nextInt();
            System.out.print("Enter the guest name: ");
            String name = sc.next();
            System.out.print("Enter the contact number: ");
            String contact = sc.next();
            if(checkDuplicate(id)){
                throw new InvalidGuestException("Guest with same ID already exist");
            } else if (name == null) {
                throw new InvalidGuestException("Name should not be empty");
            } else if (contact == null) {
                throw new InvalidGuestException("Guest should have contact details");
            }
            Guest guest = new Guest(id,name,contact);
            guestList.add(guest);
        } catch (InvalidGuestException e){
            System.out.println("Exception: "+e.getMessage());
        }catch (Exception e){
            System.out.println("Exception: "+e.getMessage());
        }

    }

    boolean checkDuplicate(int id){
        for(Guest g: guestList){
            if(g.getGuestId()==id){
                return true;
            }
        }
        return false;
    }

    void viewGuests(){
        for(Guest obj:guestList){
            System.out.println();
            System.out.println("Guest ID: "+obj.getGuestId());
            System.out.println("Guest Name: "+obj.getGuestName());
            System.out.println("Guest Contact: "+obj.getPhoneNumber());
            System.out.println();
        }
    }

}
