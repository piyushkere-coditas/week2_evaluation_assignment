package HMS.US_3;

import java.util.LinkedHashMap;
import java.util.Map;

class RoomNotFoundException extends Exception{
    RoomNotFoundException(String message){
        super(message);
    }
}

public abstract class BaseRoom{
    LinkedHashMap<String,String> rooms = new LinkedHashMap<>();

    public abstract void setRoom();
    public abstract void bookRoom(String room) throws RoomNotFoundException;
    public abstract void unBookRoom(String room) throws RoomNotFoundException;

    public void showAll(){
        for (Map.Entry<String, String> r : rooms.entrySet()) {
            System.out.println(r.getKey() + " : " + r.getValue());
        }
    }
}
