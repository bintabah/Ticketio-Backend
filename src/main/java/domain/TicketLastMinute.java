package domain;

import java.sql.Date;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("last_minute")
public class TicketLastMinute extends Ticket {
    private double discount;

    public TicketLastMinute() {
    }

    public TicketLastMinute(String noPlace, String code, String status, Date datePurchased, double discount) {
        super(noPlace, code, status, datePurchased);
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
}
