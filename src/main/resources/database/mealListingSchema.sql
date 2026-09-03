--DROP TABLE IF EXISTS listings;
CREATE TABLE IF NOT EXISTS listings(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) not null,
    description TEXT not null,
    imgByte BLOB,
    cuisineType VARCHAR(255) not null,
    dietaryType JSON not null,                                  -- store as array
    ingredients JSON not null,                                  -- store as array
    price DOUBLE not null,
    portions INT not null,
    isActive BOOLEAN NOT NULL DEFAULT TRUE,                     -- is it part of their active menu
    dateReleased TIMESTAMP DEFAULT (CURRENT_TIMESTAMP()),

    cookID INT,
    FOREIGN KEY (cookID) REFERENCES Users(id) ON DELETE CASCADE
);