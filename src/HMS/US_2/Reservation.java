package HMS.US_2;

import java.util.ArrayList;

abstract class Reservation {
    int guestID;
    String date;
    String type;

    Reservation(int id,String date,String type){
        this.guestID = id;
        this.date = date;
        this.type = type;
    }
    static ArrayList<Reservation> reservationsList = new ArrayList<>();

    abstract void addReservation(Reservation reservation);

    @Override
    public String toString() {
        return type + ": Guest ID: " + guestID + ",Date: " + date;
    }

    static void displayList(){
        for(Reservation obj:reservationsList){
            System.out.println(obj);
        }
    }

    static void getID(){
        for (Reservation id: reservationsList){
            System.out.println(id.guestID);
        }
    }
}
