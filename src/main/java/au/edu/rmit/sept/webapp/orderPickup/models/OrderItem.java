package au.edu.rmit.sept.webapp.orderPickup.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    private long id;
    private long orderID;                   // if this is NOT NULL, it has been ordered, else in cart
    private Integer listingID;
    private String itemName;
    private int quantity;
    private BigDecimal unitPrice;

    private Date datePickup;
    private Time timePickup;

    private boolean prepared;
    private int buyerID;                    // for when the order hasn't been placed and still in cart


    // returns the total amount of the order
    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

}