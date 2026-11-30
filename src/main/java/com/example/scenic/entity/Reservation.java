package com.example.scenic.entity;
import java.time.LocalDate;
public class Reservation {
    private int id;
    private int ticketId;
    private String ticketName;
    private String visitorName;
    private LocalDate visitDate;
    private String status;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }
    public String getTicketName() { return ticketName; }
    public void setTicketName(String ticketName) { this.ticketName = ticketName; }
    public String getVisitorName() { return visitorName; }
    public void setVisitorName(String visitorName) { this.visitorName = visitorName; }
    public LocalDate getVisitDate() { return visitDate; }
    public void setVisitDate(LocalDate visitDate) { this.visitDate = visitDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
