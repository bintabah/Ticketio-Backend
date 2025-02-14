package domain;

import java.sql.Date;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("last_minute")
/**
 * TicketLastMinute class
 */
public class TicketLastMinute extends Ticket {
    private double discount;

    /**
     * Default constructor
     */
    public TicketLastMinute() {
    }

    /**
     * @param noPlace
     * @param code
     * @param status
     * @param datePurchased
     * @param discount
     * Define the ticket number, code, status, date purchased and discount
     */
    public TicketLastMinute(String noPlace, String code, String status, Date datePurchased, double discount) {
        super(noPlace, code, status, datePurchased);
        this.discount = discount;
    }

    /**
     * @return
     * Return the discount
     */
    public double getDiscount() {
        return discount;
    }

    /**
     * @param discount
     * Set the discount
     */
    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
