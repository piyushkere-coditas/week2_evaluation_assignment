package HMS.US_2;

class InvalidReservationException extends Exception{
    InvalidReservationException(String message){
        super(message);
    }
}
public class RoomReservation extends Reservation{
    final String type = "Room Reservation";
    int guestID;
    String date;

    RoomReservation(int guestID,String date){
        super(guestID,date,"Room Reservation");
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
