package HMS.US_2;

import jdk.jfr.Event;

public class EventHallReservation extends Reservation{
    final String type = "Event hall Reservation";
    int guestID;
    String date;

    EventHallReservation(int guestID, String date){
        super(guestID, date, "Event Hall Reservation");
    }

    @Override
    void addReservation(Reservation reservation) {
        try{
            for(Reservation r: reservationsList){
                if(r.guestID == reservation.guestID){
                    throw new InvalidReservationException("Guest already exist");
                } else if (r.date.equals(reservation.date)) {
                    throw new InvalidReservationException("Date not available");
                }
            }
            reservationsList.add(reservation);
            System.out.println("---Room reservation completed---");
            System.out.println();

        }catch (InvalidReservationException e){
            System.out.println("Exception: "+e.getMessage());
        }

    }
}
