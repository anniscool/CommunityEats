DROP TABLE IF EXISTS Users;
CREATE TABLE IF NOT EXISTS Users(
                                    id INT PRIMARY KEY AUTO_INCREMENT,
                                    email VARCHAR(255) UNIQUE NOT NULL,
                                    password TEXT NOT NULL,                                     -- not sure how long this is (hashed), does it need UNIQUE constraint?
                                    firstName VARCHAR(255) NOT NULL,
                                    middleName VARCHAR(255),
                                    lastName VARCHAR(255) NOT NULL,
                                    phoneNum VARCHAR(12) NOT NULL,
                                    userType ENUM('buyer', 'cook', 'admin') NOT NULL,
                                    strikes INT NOT NULL DEFAULT 0,
                                    isBanned BOOLEAN NOT NULL DEFAULT FALSE,
                                    dateJoined DATE DEFAULT (CURRENT_DATE()),


    -- more for cooks
                                    cuisines JSON,                         -- add an array of their cuisine specialities
    -- rating FLOAT DEFAULT 0,
                                    street VARCHAR(255),
                                    postcode INT,
                                    state VARCHAR(3),

    -- identity and display fields for cooks' profile
                                    bio VARCHAR(300),
                                    city VARCHAR(255)
);