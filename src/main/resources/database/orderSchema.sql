--DROP TABLE IF EXISTS ORDERS;
CREATE TABLE IF NOT EXISTS ORDERS(
    id INT PRIMARY KEY AUTO_INCREMENT,
    orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
    quantity INT NOT NULL DEFAULT 1,
    pickupDate DATE NOT NULL DEFAULT (CURRENT_DATE()),
    pickupTime TIME,

    mealID INT,
    FOREIGN KEY (mealID) REFERENCES Listings(id) ON DELETE CASCADE,

    buyerID INT,
    FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);