--DROP TABLE IF EXISTS Orders;
CREATE TABLE IF NOT EXISTS Orders(
    id INT PRIMARY KEY AUTO_INCREMENT,
    orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
    quantity INT NOT NULL DEFAULT 1,
    pickupDate DATE,
    pickupTime TIME,

    mealID INT,
    FOREIGN KEY (mealID) REFERENCES Listings(id) ON DELETE CASCADE,

    buyerID INT,
    FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);