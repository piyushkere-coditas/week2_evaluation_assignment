package HMS.US_3;

public class StandardRoom extends BaseRoom {
    @Override
    public void setRoom() {
        rooms.put("StandardRoom_1","Available");
        rooms.put("StandardRoom_2","Not Available");
    }

    @Override
    public void bookRoom(String room) throws RoomNotFoundException {

        if (!rooms.containsKey(room)) {
            throw new RoomNotFoundException("Room does not exist");
        }
        if (rooms.get(room).equals("Not Available")) {
            System.out.println("Room already booked");
        } else {
            rooms.put(room, "Not Available");
            System.out.println("Room booked successfully");
        }
    }

    @Override
    public void unBookRoom(String room) throws RoomNotFoundException {

        if (!rooms.containsKey(room)) {
            throw new RoomNotFoundException("Room does not exist");
        }
        rooms.put(room, "Available");
        System.out.println("Room unbooked successfully");
    }
}
