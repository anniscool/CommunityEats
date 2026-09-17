
CREATE TABLE IF NOT EXISTS Orders(
    id LONG PRIMARY KEY AUTO_INCREMENT,
    orderStatus ENUM('accepted', 'rejected', 'unconfirmed') NOT NULL DEFAULT 'unconfirmed',
    cookStatus ENUM('newOrder', 'preparing', 'ready', 'pickedUp', 'cancelled') NOT NULL DEFAULT 'newOrder',
    quantity INT NOT NULL DEFAULT 1,
    pickupDate DATE NOT NULL DEFAULT CURRENT_DATE(),
    pickupTime TIME,
    timePlaced TIME NOT NULL DEFAULT CURRENT_TIME(),
    total FLOAT NOT NULL,
    completedAt TIMESTAMP NULL,

    mealID INT,
    FOREIGN KEY (mealID) REFERENCES Listings(id) ON DELETE CASCADE,

    buyerID INT,
    FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE
);

CREATE TABLE OrderItems (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    orderID BIGINT NOT NULL,
    listingID INT,

    -- keep snapshots so old orders don't change
    -- if the listing changes later.
    itemName VARCHAR(255) NOT NULL,
    quantity INT NOT NULL,
    unitPrice DECIMAL(10, 2) NOT NULL,
    prepared BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (orderID)
        REFERENCES Orders(id)
        ON DELETE CASCADE,

    FOREIGN KEY (listingID)
        REFERENCES Listings(id)
        ON DELETE SET NULL
);