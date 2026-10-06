DROP TABLE IF EXISTS Reviews;
CREATE TABLE IF NOT EXISTS Reviews(
                                      id INT PRIMARY KEY AUTO_INCREMENT,
                                      rating INT NOT NULL,
                                      review TEXT,
                                      datePosted DATE NOT NULL DEFAULT (CURRENT_DATE()),

    -- for all CRUD: can fetch cook status from order -> if completed, then allow review
                                      orderID INT NOT NULL,
                                      FOREIGN KEY (orderID) REFERENCES Orders(id) ON DELETE CASCADE,

    -- for CUD in CRUD: use this to check what the review actually applies to
                                      orderItemID BIGINT NOT NULL,
                                      FOREIGN KEY (orderItemID) REFERENCES OrderItems(id) ON DELETE CASCADE,

    -- for R in CRUD: use this to check what food the review is for.
                                      listingID INT NOT NULL,
                                      FOREIGN KEY (listingID) REFERENCES Listings(id) ON DELETE CASCADE,

                                      buyerID INT NOT NULL,
                                      FOREIGN KEY  (buyerID) REFERENCES Users(id) ON DELETE CASCADE,

                                      cookID INT NOT NULL,
                                      FOREIGN KEY  (cookID) REFERENCES Users(id) ON DELETE CASCADE,

                                      UNIQUE (orderItemID)
);