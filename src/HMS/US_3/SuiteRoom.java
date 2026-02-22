package HMS.US_3;

public class SuiteRoom extends BaseRoom{
    @Override
    public void setRoom() {
        rooms.put("SuiteRoom_1","Available");
        rooms.put("SuiteRoom_2","Available");
    }

    @Override
    public void bookRoom(String room) throws RoomNotFoundException {
        if (rooms.get(room).equals("Not Available")){
            System.out.println("Room already booked");
        } else if (rooms.get(room).equals("Available")) {
            rooms.put(room,"Not Available");
        } else if (rooms.containsKey(room)) {
            throw new RoomNotFoundException("Room does not exist");
        }
    }

    @Override
    public void unBookRoom(String room) throws RoomNotFoundException {
        if (rooms.containsKey(room)) {
            throw new RoomNotFoundException("Room does not exist");
        }
        rooms.put(room,"Room Unbooked");
    }
}
