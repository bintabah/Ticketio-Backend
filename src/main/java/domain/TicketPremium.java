package domain;

import java.sql.Date;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("premium")
/**
 * TicketPremium class
 */
public class TicketPremium extends Ticket {
    private String vipCode;
    private double extraCost;

    /**
     * Default constructor
     */
    public TicketPremium() {
    }

    /**
     * @param noPlace
     * @param code
     * @param status
     * @param datePurchased
     * @param vipCode
     * @param extraCost
     * Define the ticket number, code, status, date purchased, vip code and extra cost
     */
    public TicketPremium(String noPlace, String code, String status, Date datePurchased, String vipCode, double extraCost) {
        super(noPlace, code, status, datePurchased);
        this.vipCode = vipCode;
        this.extraCost = extraCost;
    }

    /**
     * @return
     * Return the vip code
     */
    public String getVipCode() {
        return vipCode;
    }

    /**
     * @param vipCode
     * Set the vip code
     */
    public void setVipCode(String vipCode) {
        this.vipCode = vipCode;
    }

    /**
     * @return
     * Return the extra cost
     */
    public double getExtraCost() {
        return extraCost;
    }

    /**
     * @param extraCost
     * Set the extra cost
     */
    public void setExtraCost(double extraCost) {
        this.extraCost = extraCost;
    }
}