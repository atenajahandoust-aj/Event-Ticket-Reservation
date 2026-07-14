package ir.ticketreservation.model;

import ir.ticketreservation.enums.EventStatus;

import java.sql.PreparedStatement;

public class EventModel {
    private int id;
    private String title;
    private String location;
    private int capacity;
    private int reservedCount;
    private double ticketPrice;
    private EventStatus status;

    public EventModel(int id, String title, String location, int capacity, int reservedCount, double ticketPrice, EventStatus status) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.capacity = capacity;
        this.reservedCount = reservedCount;
        this.ticketPrice = ticketPrice;
        this.status = status;
    }

    public EventModel(String title, String location, int capacity, int reservedCount, double ticketPrice, EventStatus status) {
        this.title = title;
        this.location = location;
        this.capacity = capacity;
        this.reservedCount = reservedCount;
        this.ticketPrice = ticketPrice;
        this.status = status;
    }

    public EventModel() {

    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getReservedCount() {
        return reservedCount;
    }

    public void setReservedCount(int reservedCount) {
        this.reservedCount = reservedCount;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "EventModel{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", reservedCount=" + reservedCount +
                ", ticketPrice=" + ticketPrice +
                ", status=" + status +
                '}';
    }

}
