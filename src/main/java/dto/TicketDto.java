package dto;

import domain.Ticket;

public class TicketDto {
    private Long ticketId;
    private String noPlace;
    private String code;
    private String status;
    private String datePurchased;
    private Long eventId;
    private Long userId;

    public TicketDto() {
    }

    public TicketDto(Ticket ticket) {
        this.ticketId = ticket.getTicketId();
        this.noPlace = ticket.getNoplace();
        this.code = ticket.getCode();
        this.status = ticket.getStatus();
        this.datePurchased = ticket.getDatePurchased().toString();
        this.eventId = ticket.getEvent() != null ? ticket.getEvent().getEventId() : null;
        this.userId = ticket.getUser() != null ? ticket.getUser().getUserId() : null;
    }

    public Long getTicketId() { return ticketId; }
    public String getNoPlace() { return noPlace; }
    public String getCode() { return code; }
    public String getStatus() { return status; }
    public String getDatePurchased() { return datePurchased; }
    public Long getEventId() { return eventId; }
    public Long getUserId() { return userId; }

    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }
    public void setNoPlace(String noPlace) { this.noPlace = noPlace; }
    public void setCode(String code) { this.code = code; }
    public void setStatus(String status) { this.status = status; }
    public void setDatePurchased(String datePurchased) { this.datePurchased = datePurchased; }
    public void setEventId(Long eventId) { this.eventId = eventId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
