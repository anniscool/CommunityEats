ALTER TABLE USERS MODIFY COLUMN middleName VARCHAR(255) NULL;       -- comment out after one run

INSERT INTO users (email,password, firstName, lastName, phoneNum, userType)
VALUES ("john.doe@gmail.com", "rootUser123!", "John", "Doe",
        "0420890567", 'buyer'
       );