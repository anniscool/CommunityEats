
CREATE TABLE IF NOT EXISTS Orders(
    id LONG PRIMARY KEY AUTO_INCREMENT,
    orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
    cookStatus ENUM('newOrder', 'preparing', 'ready', 'closed') NOT NULL DEFAULT 'newOrder',
    quantity INT NOT NULL DEFAULT 1,
    pickupDate DATE NOT NULL DEFAULT CURRENT_DATE(),
    pickupTime TIME,
    timePlaced TIME NOT NULL DEFAULT CURRENT_TIME(),
    total FLOAT NOT NULL,

    mealID INT,
    FOREIGN KEY (mealID) REFERENCES Listings(id) ON DELETE CASCADE,

    buyerID INT,
    FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);