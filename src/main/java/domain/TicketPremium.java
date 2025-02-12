package domain;

import java.sql.Date;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("premium")
public class TicketPremium extends Ticket {
    private String vipCode;
    private double extraCost;

    public TicketPremium() {
    }

    public TicketPremium(String noPlace, String code, String status, Date datePurchased, String vipCode, double extraCost) {
        super(noPlace, code, status, datePurchased);
        this.vipCode = vipCode;
        this.extraCost = extraCost;
    }

    public String getVipCode() {
        return vipCode;
    }

    public void setVipCode(String vipCode) {
        this.vipCode = vipCode;
    }

    public double getExtraCost() {
        return extraCost;
    }

    public void setExtraCost(double extraCost) {
        this.extraCost = extraCost;
    }
}