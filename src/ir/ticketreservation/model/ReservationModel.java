package ir.ticketreservation.model;

import ir.ticketreservation.enums.ReservationStatus;

import java.util.Date;

public class ReservationModel {
    private int id;
    private String customerName;
    private String customerPhone;
    private int eventId;
    private int ticketCount;
    private Date reservationDate;
    private ReservationStatus reservationStatus;

    public ReservationModel(int id, String customerName, String customerPhone, int eventId, int ticketCount, Date reservationDate, ReservationStatus reservationStatus) {
        this.id = id;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.eventId = eventId;
        this.ticketCount = ticketCount;
        this.reservationDate = reservationDate;
        this.reservationStatus = reservationStatus;
    }

    public ReservationModel(String customerName, String customerPhone, int eventId, int ticketCount, Date reservationDate, ReservationStatus reservationStatus) {
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.eventId = eventId;
        this.ticketCount = ticketCount;
        this.reservationDate = reservationDate;
        this.reservationStatus = reservationStatus;
    }

    public ReservationModel() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(int ticketCount) {
        this.ticketCount = ticketCount;
    }

    public java.sql.Date getReservationDate() {
        return (java.sql.Date) reservationDate;
    }

    public void setReservationDate(Date reservationDate) {
        this.reservationDate = reservationDate;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    @Override
    public String toString() {
        return "ReservationModel{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", eventId=" + eventId +
                ", ticketCount=" + ticketCount +
                ", reservationDate=" + reservationDate +
                ", reservationStatus=" + reservationStatus +
                '}';
    }
}
