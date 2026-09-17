package au.edu.rmit.sept.webapp.orderPickup.models;

import au.edu.rmit.sept.webapp.mealListing.internal.Listing;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItem {
    private int orderItemID;
    private Listing listing;
    private int quantity;
    private boolean prepared;

    public OrderItem() {
    }

    public OrderItem(
            int orderItemID,
            Listing listing,
            int quantity,
            boolean prepared
    ) {
        this.orderItemID = orderItemID;
        this.listing = listing;
        this.quantity = quantity;
        this.prepared = prepared;
    }
}
