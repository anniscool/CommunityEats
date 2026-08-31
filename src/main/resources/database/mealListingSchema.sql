DROP TABLE IF EXISTS listings;
CREATE TABLE listings(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) not null,
    description TEXT not null,
    imgByte BLOB,
    cuisineType VARCHAR(255) not null,
    dietaryType VARCHAR(255) not null,
    ingredients TEXT not null,
    price DOUBLE not null,
    portions INT not null,
    address TEXT not null,
    dateReleased TIMESTAMP DEFAULT CURRENT_TIMESTAMP()
);