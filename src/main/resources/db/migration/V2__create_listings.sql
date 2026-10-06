DROP TABLE IF EXISTS Listings;
CREATE TABLE IF NOT EXISTS Listings(
                                       id INT PRIMARY KEY AUTO_INCREMENT,
                                       name VARCHAR(255) not null,
                                       description TEXT not null,
                                       img TEXT,
                                       cuisineType VARCHAR(255) not null,
                                       dietaryType JSON ,                                  -- store as array
                                       ingredients  JSON ,                                  -- store as array
                                       price DOUBLE not null,
                                       portions INT not null,
                                       isActive BOOLEAN NOT NULL DEFAULT TRUE,                     -- is it part of their active menu

    -- address
                                       streetAddress VARCHAR(255) not null,
                                       cityAddress VARCHAR(255),
                                       postcodeAddress INT not null,
                                       stateAddress VARCHAR(3) not null,

                                       dateReleased TIMESTAMP DEFAULT CURRENT_TIMESTAMP(),
                                       pickupDate JSON,
                                       pickupTimes JSON,-- store as array so buyer can pick later on
--    mealRating FLOAT DEFAULT 0,
                                       cookId INT,
                                       dietaryPreferences JSON,
                                       FOREIGN KEY (cookId) REFERENCES Users(id) ON DELETE CASCADE
);