package HMS.US_1;

public class Guest {
    private int guestId;
    private String guestName;
    private String phoneNumber;

    Guest(int id,String name,String phone){
        this.guestId = id;
        this.guestName = name;
        this.phoneNumber = phone;
    }

    public int getGuestId() {
        return guestId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Guest{" +
                "guestId=" + guestId +
                ", guestName='" + guestName + '\'' +
                ", phoneNumber=" + phoneNumber +
                '}';
    }
}
