--DROP TABLE IF EXISTS Orders;
CREATE TABLE IF NOT EXISTS Orders(
    id LONG PRIMARY KEY AUTO_INCREMENT,
    orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
    pickupDate DATE NOT NULL DEFAULT CURRENT_DATE(),
    pickupTime TIME,
    timePlaced TIME NOT NULL DEFAULT CURRENT_TIME(),

    // store all the items placed in the order
    orderItems JSON NOT NULL,

    buyerID INT,
    FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);