package model;

public class Booking {

    private int id;
    private String customerName;
    private int eventId;
    private String status;

    public Booking(int id, String customerName, int eventId, String status) {
        this.id = id;
        this.customerName = customerName;
        this.eventId = eventId;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getEventId() {
        return eventId;
    }

    public String getStatus() {
        return status;
    }
}