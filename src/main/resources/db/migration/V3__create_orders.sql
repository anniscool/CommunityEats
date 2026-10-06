DROP TABLE IF EXISTS Orders;
CREATE TABLE IF NOT EXISTS Orders(
                                     id LONG PRIMARY KEY AUTO_INCREMENT,
                                     orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
                                     cookStatus ENUM('newOrder', 'preparing', 'ready', 'pickedUp', 'cancelled') NOT NULL DEFAULT 'newOrder',
                                     quantity INT NOT NULL DEFAULT 1,            -- the number of order items in the order
                                     pickupDate DATE NOT NULL DEFAULT CURRENT_DATE(),
                                     pickupTime TIME,
                                     timePlaced TIME NOT NULL DEFAULT CURRENT_TIME(),
                                     total FLOAT NOT NULL,
                                     completedAt TIMESTAMP NULL,

                                     buyerID INT,
                                     FOREIGN KEY (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);

CREATE TABLE OrderItems (
                            id BIGINT PRIMARY KEY AUTO_INCREMENT,
                            orderID BIGINT,                        -- not automatically tied with an order if it's still in the cart => null
                            listingID INT,
                            buyerID INT,                            -- track who has placed it in cart / ordered it

    -- keep snapshots so old orders don't change
    -- if the listing changes later.
                            itemName VARCHAR(255) NOT NULL,
                            quantity INT NOT NULL,
                            unitPrice DECIMAL(10, 2) NOT NULL,
                            prepared BOOLEAN NOT NULL DEFAULT FALSE,


    -- set the pickup dates and times
                            datePickup DATE NOT NULL DEFAULT CURRENT_DATE(),
                            timePickup TIME NOT NULL DEFAULT CURRENT_TIME(),


                            FOREIGN KEY (orderID)
                                REFERENCES Orders(id)
                                ON DELETE CASCADE,

                            FOREIGN KEY (listingID)
                                REFERENCES Listings(id)
                                ON DELETE SET NULL,

                            FOREIGN KEY (buyerID)
                                REFERENCES Users(id)
                                ON DELETE CASCADE
);