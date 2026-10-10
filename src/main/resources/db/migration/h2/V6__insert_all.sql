-- NOTE: this data has been generated via an LLM. this data is automaticaly inserted into the H2 database upon running the app

-- Cook
INSERT INTO Users (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned, bio, cuisines, street, city, postcode, state)
VALUES (
           'cook@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',              -- note: maps to password
           'Maria', NULL, 'Santos',
           '0412345678',
           'cook',
           0, FALSE,
           'Home cook specialising in Filipino and Southeast Asian comfort food. Cooking for 10+ years, love sharing family recipes.',
           '["Thai", "Vietnamese"]' FORMAT JSON,
           '22 Rosewood Street',
           'Melbourne',
           3072,
           'VIC'
       ),
       (
           'suzycooks@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',              -- note: maps to password
           'Suzy', NULL, 'Cooks',
           '0412345677',
           'cook',
           0, FALSE,
           'Home cook specialising in Vietnamese food. Cooking for 2+ years, love sharing family recipes.',
           '["Filipino", "Thai", "Vietnamese"]' FORMAT JSON,
           '100 Swanston St',
           'Melbourne',
           3000,
           'VIC'
       );

-- Buyer
INSERT INTO Users (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned)
VALUES (
           'buyer@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',          -- note: maps to password
           'Jack', NULL, 'Nguyen',
           '0498765432',
           'buyer',
           0, FALSE
       ),
       (
           'sylvia@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',          -- note: maps to password
           'Sylvia', NULL, 'Patterson',
           '0420333444',
           'buyer',
           0, FALSE
       );

-- Admin
INSERT INTO Users (email, password, firstName, lastName, phoneNum, userType)
VALUES (
           'admin@test.com', '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC', 'Admin', 'User', '0489766098', 'admin'
       );

-- CHANGED cookID to cookId

-- listings
-- listings
INSERT INTO Listings
(name, description, img, cuisineType, dietaryType, ingredients, price, portions,
 isActive, streetAddress, cityAddress, stateAddress, postcodeAddress,
 pickupDate, pickupTimes, cookId, dietaryPreferences)
VALUES
    (
        'Chicken Adobo',
        'Classic Filipino braised chicken in soy sauce, vinegar and garlic, served with steamed rice.',
        '/images/mealListingImages/chickenAdobo.jpg',
        'FILIPINO',
        '["LACTOSEFREE", "EGGFREE", "NUTFREE", "DAIRYFREE"]' FORMAT JSON,
        '["Chicken thigh", "Soy sauce", "Vinegar", "Garlic", "Bay leaves", "Rice"]' FORMAT JSON,
        14.50, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 2, CURRENT_DATE)),
        '["12:00:00", "18:00:00"]' FORMAT JSON,
        1,
        '["HALAL"]' FORMAT JSON
    ),
    (
        'Pork Sinigang',
        'Sour tamarind soup with pork, vegetables and rice on the side.',
        '/images/mealListingImages/porkSinigang.jpg',
        'FILIPINO',
        '["LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE", "DAIRYFREE"]' FORMAT JSON,
        '["Pork ribs", "Tamarind", "Kangkong", "Radish", "Tomato", "Rice"]' FORMAT JSON,
        15.00, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 3, CURRENT_DATE)),
        '["18:30:00", "19:00:00"]' FORMAT JSON,
        1,
        '[]' FORMAT JSON
    ),
    (
        'Pancit Bihon',
        'Stir-fried rice noodles with vegetables and chicken.',
        '/images/mealListingImages/pancitBihon.jpg',
        'FILIPINO',
        '["DAIRYFREE", "LACTOSEFREE", "NUTFREE"]' FORMAT JSON,
        '["Rice noodles", "Chicken", "Carrot", "Cabbage", "Soy sauce"]' FORMAT JSON,
        13.00, 3, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 2, CURRENT_DATE), DATEADD('DAY', 3, CURRENT_DATE), DATEADD('DAY', 4, CURRENT_DATE)),
        '["12:00:00", "13:00:00", "17:30:00"]' FORMAT JSON,
        1,
        '["HALAL"]' FORMAT JSON
    ),
    (
        'Lumpia Shanghai',
        'Crispy Filipino spring rolls filled with seasoned pork and vegetables, 10 pieces.',
        '/images/mealListingImages/lumpiaShanghai.jpg',
        'FILIPINO',
        '["DAIRYFREE", "LACTOSEFREE", "NUTFREE", "EGGFREE"]' FORMAT JSON,
        '["Pork mince", "Carrot", "Spring onion", "Spring roll wrapper"]' FORMAT JSON,
        10.00, 4, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 2, CURRENT_DATE)),
        '["17:00:00"]' FORMAT JSON,
        1,
        '[]' FORMAT JSON
    ),
    (
        'Beef Kare-Kare',
        'Oxtail and vegetable stew in rich peanut sauce, served with bagoong.',
        '/images/mealListingImages/beefKareKare.jpg',
        'FILIPINO',
        '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE"]' FORMAT JSON,
        '["Oxtail", "Peanut butter", "Eggplant", "Green beans", "Bok choy"]' FORMAT JSON,
        17.50, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 3, CURRENT_DATE), DATEADD('DAY', 4, CURRENT_DATE)),
        '["19:00:00", "19:30:00"]' FORMAT JSON,
        1,
        '["HALAL"]' FORMAT JSON
    ),
    (
        'Sisig',
        'Sizzling chopped pork with onions, chili and calamansi.',
        '/images/mealListingImages/sisig.jpg',
        'FILIPINO',
        '["GLUTENFREE", "NUTFREE", "LACTOSEFREE"]' FORMAT JSON,
        '["Pork", "Onion", "Chili", "Calamansi", "Mayonnaise"]' FORMAT JSON,
        16.00, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 3, CURRENT_DATE)),
        '["19:30:00"]' FORMAT JSON,
        1,
        '[]' FORMAT JSON
    ),
    (
        'Pad Thai',
        'Stir-fried rice noodles with tamarind sauce, tofu, egg, bean sprouts and peanuts.',
        '/images/mealListingImages/padThai.jpg',
        'THAI',
        '["SOYFREE"]' FORMAT JSON,
        '["Rice noodles", "Tofu", "Egg", "Bean sprouts", "Peanuts", "Tamarind sauce"]' FORMAT JSON,
        13.50, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 2, CURRENT_DATE)),
        '["12:30:00", "18:30:00"]' FORMAT JSON,
        1,
        '["VEGETARIAN"]' FORMAT JSON
    ),
    (
        'Green Curry Chicken',
        'Thai green curry with chicken, eggplant and Thai basil, served with jasmine rice.',
        '/images/mealListingImages/greenCurryChicken.jpg',
        'THAI',
        '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE"]' FORMAT JSON,
        '["Chicken", "Green curry paste", "Coconut milk", "Eggplant", "Thai basil", "Rice"]' FORMAT JSON,
        15.50, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 2, CURRENT_DATE)),
        '["18:00:00"]' FORMAT JSON,
        1,
        '["HALAL"]' FORMAT JSON
    ),
    (
        'Tom Yum Soup',
        'Hot and sour Thai soup with prawns, mushrooms and lemongrass.',
        '/images/mealListingImages/tomYumSoup.jpg',
        'THAI',
        '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE"]' FORMAT JSON,
        '["Prawns", "Lemongrass", "Mushroom", "Lime leaves", "Chili", "Fish sauce"]' FORMAT JSON,
        12.00, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 2, CURRENT_DATE), DATEADD('DAY', 4, CURRENT_DATE)),
        '["18:30:00", "19:00:00"]' FORMAT JSON,
        1,
        '["PESCATARIAN"]' FORMAT JSON
    ),
    (
        'Mango Sticky Rice',
        'Sweet coconut sticky rice with fresh mango slices.',
        '/images/mealListingImages/mangoStickyRice.jpg',
        'THAI',
        '["GLUTENFREE", "EGGFREE", "NUTFREE", "DAIRYFREE", "LACTOSEFREE", "SOYFREE"]' FORMAT JSON,
        '["Glutinous rice", "Coconut milk", "Mango", "Sugar"]' FORMAT JSON,
        9.00, 2, TRUE,
        '22 Rosewood Street', 'Preston', 'VIC', 3072,
        JSON_ARRAY(DATEADD('DAY', 3, CURRENT_DATE), DATEADD('DAY', 4, CURRENT_DATE)),
        '["12:00:00", "17:00:00"]' FORMAT JSON,
        1,
        '["VEGAN", "VEGETARIAN", "HALAL", "KOSHER"]' FORMAT JSON
    ),
    (
        'Pho Bo',
        'Vietnamese beef noodle soup with fresh herbs and bean sprouts.',
        '/images/mealListingImages/phoBo.jpg',
        'VIETNAMESE',
        '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE"]' FORMAT JSON,
        '["Rice noodles", "Beef", "Beef broth", "Bean sprouts", "Basil", "Lime"]' FORMAT JSON,
        14.00, 2, TRUE,
        '100 Swanston St', 'Melbourne', 'VIC', 3000,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 3, CURRENT_DATE)),
        '["19:00:00", "19:30:00"]' FORMAT JSON,
        2,
        '["HALAL"]' FORMAT JSON
    ),
    (
        'Banh Mi',
        'Vietnamese baguette with grilled pork, pickled vegetables and coriander.',
        '/images/mealListingImages/banhMi.jpg',
        'VIETNAMESE',
        '["DAIRYFREE", "LACTOSEFREE", "NUTFREE"]' FORMAT JSON,
        '["Baguette", "Pork", "Carrot", "Daikon", "Coriander"]' FORMAT JSON,
        10.50, 1, TRUE,
        '100 Swanston St', 'Melbourne', 'VIC', 3000,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 2, CURRENT_DATE)),
        '["12:15:00", "12:45:00"]' FORMAT JSON,
        2,
        '[]' FORMAT JSON
    ),
    (
        'Vietnamese Spring Rolls',
        'Fresh rice paper rolls with prawn, vermicelli and herbs, served with a peanut dipping sauce.',
        '/images/mealListingImages/vietnameseSpringRolls.jpg',
        'VIETNAMESE',
        '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE"]' FORMAT JSON,
        '["Rice paper", "Prawn", "Vermicelli noodles", "Lettuce", "Mint", "Peanut sauce"]' FORMAT JSON,
        11.00, 3, TRUE,
        '100 Swanston St', 'Melbourne', 'VIC', 3000,
        JSON_ARRAY(DATEADD('DAY', 2, CURRENT_DATE), DATEADD('DAY', 5, CURRENT_DATE)),
        '["17:30:00", "18:00:00"]' FORMAT JSON,
        2,
        '["PESCATARIAN"]' FORMAT JSON
    ),
    (
        'Bun Cha',
        'Grilled pork patties with rice vermicelli, herbs and dipping sauce.',
        '/images/mealListingImages/bunCha.jpg',
        'VIETNAMESE',
        '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE"]' FORMAT JSON,
        '["Pork mince", "Rice vermicelli", "Lettuce", "Herbs", "Fish sauce"]' FORMAT JSON,
        14.50, 2, TRUE,
        '100 Swanston St', 'Melbourne', 'VIC', 3000,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 3, CURRENT_DATE)),
        '["18:00:00", "18:30:00"]' FORMAT JSON,
        1,
        '[]' FORMAT JSON
    ),
    (
        'Vietnamese Iced Coffee Flan',
        'Silky egg custard flan topped with coffee and sugar.',
        '/images/mealListingImages/vietnameseIcedCoffeeFlan.jpg',
        'VIETNAMESE',
        '["GLUTENFREE", "NUTFREE", "SOYFREE"]' FORMAT JSON,
        '["Eggs", "Milk", "Coffee", "Sugar"]' FORMAT JSON,
        8.00, 4, TRUE,
        '100 Swanston St', 'Melbourne', 'VIC', 3000,
        JSON_ARRAY(DATEADD('DAY', 1, CURRENT_DATE), DATEADD('DAY', 2, CURRENT_DATE)),
        '["13:00:00", "13:30:00"]' FORMAT JSON,
        2,
        '["VEGETARIAN", "KOSHER"]' FORMAT JSON
    );
-- =====================================================
-- DUMMY ORDERS
-- =====================================================

INSERT INTO Orders
(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime, timePlaced, total, completedAt, buyerID)
VALUES
-- Completed
(1001, 'accepted', 'pickedUp', 2, '2026-09-10', '12:30:00', '10:15:00', 29.00, '2026-09-10 12:38:00',  4),
(1002, 'accepted', 'pickedUp', 1, '2026-09-11', '13:00:00', '10:30:00', 15.00, '2026-09-11 13:06:00', 3),
(1003, 'accepted', 'pickedUp', 3, '2026-09-12', '18:30:00', '14:45:00', 39.00, '2026-09-12 18:37:00',  4),
(1004, 'accepted', 'pickedUp', 3, '2026-09-13', '17:30:00', '11:20:00', 34.50, '2026-09-13 17:42:00',  3),
(1005, 'accepted', 'pickedUp', 2, '2026-09-14', '19:00:00', '12:10:00', 35.00, '2026-09-14 19:08:00',  4),
(1006, 'accepted', 'pickedUp', 2, '2026-09-15', '19:30:00', '11:45:00', 32.00, '2026-09-15 19:38:00',  3),
(1007, 'accepted', 'pickedUp', 3, '2026-09-16', '18:30:00', '12:10:00', 36.00, '2026-09-16 18:42:00',  4),
(1008, 'accepted', 'pickedUp', 2, '2026-09-17', '19:00:00', '15:00:00', 24.50, '2026-09-17 19:12:00',  3),
(1009, 'accepted', 'pickedUp', 2, '2026-09-18', '18:00:00', '13:20:00', 25.50, '2026-09-18 18:09:00',  4),
(1015, 'accepted', 'pickedUp', 1, '2026-09-19', '12:30:00', '10:00:00', 13.00, '2026-09-19 12:38:00',  3),
(1016, 'accepted', 'pickedUp', 1, '2026-09-19', '17:15:00', '14:00:00', 10.00, '2026-09-19 17:22:00',  4),
(1017, 'accepted', 'pickedUp', 1, '2026-09-20', '19:00:00', '16:00:00', 17.50, '2026-09-20 19:07:00',  3),
(1018, 'accepted', 'pickedUp', 1, '2026-09-20', '12:45:00', '10:30:00', 13.50, '2026-09-20 12:52:00',  3),
(1019, 'accepted', 'pickedUp', 1, '2026-09-21', '17:15:00', '15:00:00', 9.00, '2026-09-21 17:20:00',  3),
(1020, 'accepted', 'pickedUp', 1, '2026-09-21', '19:15:00', '17:00:00', 14.00, '2026-09-21 19:21:00',  4),
(1010, 'accepted', 'preparing',1, DATEADD('DAY', 1, CURRENT_DATE), '18:00:00', '11:15:00', 15.50, NULL, 4),
(1011, 'accepted', 'ready',  1, DATEADD('DAY', 1, CURRENT_DATE), '18:30:00', '12:30:00', 12.00, NULL, 3),
(1012, 'unconfirmed', 'newOrder', 2, DATEADD('DAY', 2, CURRENT_DATE), '17:00:00', '16:00:00', 18.00, NULL, 4),
(1013, 'accepted', 'preparing', 1, DATEADD('DAY', 2, CURRENT_DATE), '19:00:00', '10:00:00', 14.00, NULL, 3),

-- Rejected
(1014, 'rejected', 'cancelled', 1, DATEADD('DAY', 1, CURRENT_DATE), '19:00:00', '09:00:00', 17.50, NULL, 4);

-- =====================================================
-- DUMMY ORDER ITEMS
-- =====================================================

INSERT INTO OrderItems
(orderID, listingID, buyerID, itemName, quantity, unitPrice, prepared, datePickup, timePickup)
VALUES
-- Completed orders
(1001, 1,  4, 'Chicken Adobo',            2, 14.50, TRUE, '2026-09-10', '12:30:00'),
(1002, 2,  3, 'Pork Sinigang',            1, 15.00, TRUE, '2026-09-11', '13:00:00'),
(1003, 3,  4, 'Pancit Bihon',             3, 13.00, TRUE, '2026-09-12', '18:30:00'),
(1004, 4,  3, 'Lumpia Shanghai',          2, 10.00, TRUE, '2026-09-13', '17:30:00'),
(1004, 1,  3, 'Chicken Adobo',            1, 14.50, TRUE, '2026-09-13', '17:30:00'),
(1005, 5,  4, 'Beef Kare-Kare',           2, 17.50, TRUE, '2026-09-14', '19:00:00'),
(1006, 6,  3, 'Sisig',                    2, 16.00, TRUE, '2026-09-15', '19:30:00'),
(1007, 7,  4, 'Pad Thai',                 2, 13.50, TRUE, '2026-09-16', '18:30:00'),
(1007, 10, 4, 'Mango Sticky Rice',        1, 9.00,  TRUE, '2026-09-16', '18:30:00'),
(1008, 11, 3, 'Pho Bo',                   1, 14.00, TRUE, '2026-09-17', '19:00:00'),
(1008, 12, 3, 'Banh Mi',                  1, 10.50, TRUE, '2026-09-17', '19:00:00'),
(1009, 13, 4, 'Vietnamese Spring Rolls',  1, 11.00, TRUE, '2026-09-18', '18:00:00'),
(1009, 14, 4, 'Bun Cha',                  1, 14.50, TRUE, '2026-09-18', '18:00:00'),
(1015, 3,  3, 'Pancit Bihon',             1, 13.00, TRUE, '2026-09-19', '12:30:00'),
(1016, 4,  4, 'Lumpia Shanghai',          1, 10.00, TRUE, '2026-09-19', '17:15:00'),
(1017, 5,  3, 'Beef Kare-Kare',           1, 17.50, TRUE, '2026-09-20', '19:00:00'),
(1018, 7,  3, 'Pad Thai',                 1, 13.50, TRUE, '2026-09-20', '12:45:00'),
(1019, 10, 3, 'Mango Sticky Rice',        1, 9.00,  TRUE, '2026-09-21', '17:15:00'),
(1020, 11, 4, 'Pho Bo',                   1, 14.00, TRUE, '2026-09-21', '19:15:00'),

-- Active / pending / rejected orders
(1010, 8,  4, 'Green Curry Chicken',      1, 15.50, FALSE, '2026-09-29', '18:00:00'),
(1011, 9,  3,'Tom Yum Soup',             1, 12.00, TRUE,  '2026-09-29', '18:30:00'),
(1012, 10, 4, 'Mango Sticky Rice',       2, 9.00,  FALSE, '2026-09-30', '17:00:00'),
(1013, 11, 3,'Pho Bo',                   1, 14.00, FALSE, '2026-09-30', '19:00:00'),
(1014, 5,  4, 'Beef Kare-Kare',           1, 17.50, FALSE, '2026-09-29', '19:00:00'),

-- Order Items still in the cart
(null, 10,  4, 'Mango Sticky Rice',                1, 9.00,  FALSE, DATEADD('DAY', 1, CURRENT_DATE), LOCALTIME),
(null, 12,  3, 'Banh Mi',                          1, 10.50, FALSE, DATEADD('DAY', 1, CURRENT_DATE), LOCALTIME),
(null, 15,  3, 'Vietnamese Iced Coffee Flan',      3, 8.00,  FALSE, DATEADD('DAY', 1, CURRENT_DATE), LOCALTIME),
(null, 11,  4, 'Pho Bo',                           2, 14.00, FALSE, DATEADD('DAY', 1, CURRENT_DATE), LOCALTIME);

INSERT INTO Reviews
(rating, review, datePosted, orderID, orderItemID, listingID, buyerID, cookID)
VALUES
    (5, 'Absolutely delicious! The chicken was tender and full of flavour.', '2026-09-11', 1001, 1, 1, 4, 1),
    (4, 'Really tasty and comforting. The portion was generous too.', '2026-09-12', 1002, 2, 2, 3, 1),
    (3, 'Good overall, although it could have used a little more flavour.', '2026-09-13', 1003, 3, 3, 4, 1),
    (2, 'The lumpia was a bit greasy and not as crispy as expected.', '2026-09-14', 1004, 4, 4, 3, 1),
    (5, 'The adobo was very good. I would happily order it again.', '2026-09-14', 1004, 5, 1, 3, 1),
    (4, 'The beef was tender and the peanut sauce was delicious.', '2026-09-15', 1005, 6, 5, 4, 1),
    (5, 'Really tasty and full of flavour. I would order this again.', '2026-09-16', 1006, 7, 6, 3, 1),
    (3, 'Nice pad thai, but the noodles were slightly too soft.', '2026-09-17', 1007, 8, 7, 4, 1),
    (4, 'Sweet and enjoyable dessert. The mango flavour was especially nice.', '2026-09-17', 1007, 9, 10, 4, 1),
    (5, 'The pho was delicious and tasted very fresh.', '2026-09-18', 1008, 10, 11, 3, 2),
    (4, 'Great banh mi with fresh vegetables and plenty of flavour.', '2026-09-18', 1008, 11, 12, 3, 2),
    (5, 'Fresh, flavourful and really enjoyable.', '2026-09-19', 1009, 12, 13, 4, 2),
    (4, 'The pork was delicious and the herbs added a lot of flavour.', DATEADD('DAY', -1, CURRENT_DATE), 1009, 13, 14, 4, 1),
    (2, 'A bit underwhelming this time. Noodles were slightly overcooked.', '2026-09-19', 1015, 19, 3, 3, 1),
    (1, 'Not great. the filling tasted off and it was quite oily.', '2026-09-19', 1016, 20, 4, 4, 1),
    (5, 'Even better than last time. Incredibly tender and flavourful.', '2026-09-20', 1017, 21, 5, 3, 1),
    (2, 'Noodles were a little too soft for my liking this time.', '2026-09-20', 1018, 22, 7, 3, 1),
    (2, 'Decent but not as fresh as the first time I ordered it.', '2026-09-21', 1019, 23, 10, 3, 1),
    (3, 'Good, but the broth was a little less rich than expected.', '2026-09-21', 1020, 24, 11, 4, 2);


-- offset the PK to ensure new items are following the inserted
ALTER TABLE Orders ALTER COLUMN id RESTART WITH 1021;