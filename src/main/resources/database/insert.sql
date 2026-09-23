-- NOTE: this data has been generated via an LLM. this data is automaticaly inserted into the H2 database upon running the app

-- Cook
INSERT INTO USERS (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned, bio, cuisines, rating, street, city, postcode, state)
VALUES (
           'cook@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',              -- note: maps to password
           'Maria', NULL, 'Santos',
           '0412345678',
           'cook',
           0, FALSE,
           'Home cook specialising in Filipino and Southeast Asian comfort food. Cooking for 10+ years, love sharing family recipes.',
           'Filipino',
           4.7,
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
           'Vietnamese',
           4.7,
           '100 Swanston St',
            'Melbourne',
           3000,
           'VIC'
       );

-- Buyer
INSERT INTO USERS (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned)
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

-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====
INSERT INTO listings (name, description, img, cuisineType, dietaryType, ingredients, price, portions, isActive, streetAddress, cityAddress, stateAddress, postcodeAddress, pickupDate, pickupTimes, mealRating, cookID)
VALUES
    ('Chicken Adobo', 'Classic Filipino braised chicken in soy sauce, vinegar and garlic, served with steamed rice.', '/images/mealListingImages/chickenAdobo.jpg', 'FILIPINO', '["LACTOSEFREE", "EGGFREE", "NUTFREE", "DAIRYFREE"]', '["Chicken thigh", "Soy sauce", "Vinegar", "Garlic", "Bay leaves", "Rice"]', 14.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["12:00:00", "18:00:00"]', 4.8, 1),
    ('Pork Sinigang', 'Sour tamarind soup with pork, vegetables and rice on the side.', '/images/mealListingImages/porkSinigang.jpg', 'FILIPINO', '["LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE", "DAIRYFREE"]', '["Pork ribs", "Tamarind", "Kangkong", "Radish", "Tomato", "Rice"]', 15.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["18:30:00"]', 4.6, 1),
    ('Pancit Bihon', 'Stir-fried rice noodles with vegetables and chicken.', '/images/mealListingImages/pancitBihon.jpg', 'FILIPINO', '["DAIRYFREE", "LACTOSEFREE", "NUTFREE"]', '["Rice noodles", "Chicken", "Carrot", "Cabbage", "Soy sauce"]', 13.00, 3, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["12:00:00", "13:00:00", "17:30:00"]', 4.3, 1),
    ('Lumpia Shanghai', 'Crispy Filipino spring rolls filled with seasoned pork and vegetables, 10 pieces.', '/images/mealListingImages/lumpiaShanghai.jpg', 'FILIPINO', '["DAIRYFREE", "LACTOSEFREE", "NUTFREE", "EGGFREE"]', '["Pork mince", "Carrot", "Spring onion", "Spring roll wrapper"]', 10.00, 4, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["17:00:00"]', 4.9, 1),
    ('Beef Kare-Kare', 'Oxtail and vegetable stew in rich peanut sauce, served with bagoong.', '/images/mealListingImages/beefKareKare.jpg', 'FILIPINO', '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE"]', '["Oxtail", "Peanut butter", "Eggplant", "Green beans", "Bok choy"]', 17.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["19:00:00", "19:30:00"]', 4.7, 1),
    ('Sisig', 'Sizzling chopped pork with onions, chili and calamansi.', '/images/mealListingImages/sisig.jpg', 'FILIPINO', '["GLUTENFREE", "NUTFREE", "LACTOSEFREE"]', '["Pork", "Onion", "Chili", "Calamansi", "Mayonnaise"]', 16.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["19:30:00"]', 4.5, 1),
    ('Pad Thai', 'Stir-fried rice noodles with tamarind sauce, tofu, egg, bean sprouts and peanuts.', '/images/mealListingImages/padThai.jpg', 'THAI', '["SOYFREE"]', '["Rice noodles", "Tofu", "Egg", "Bean sprouts", "Peanuts", "Tamarind sauce"]', 13.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["12:30:00", "18:30:00"]', 4.4, 1),
    ('Green Curry Chicken', 'Thai green curry with chicken, eggplant and Thai basil, served with jasmine rice.', '/images/mealListingImages/greenCurryChicken.jpg', 'THAI', '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE"]', '["Chicken", "Green curry paste", "Coconut milk", "Eggplant", "Thai basil", "Rice"]', 15.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["18:00:00"]', 4.6, 1),
    ('Tom Yum Soup', 'Hot and sour Thai soup with prawns, mushrooms and lemongrass.', '/images/mealListingImages/tomYumSoup.jpg', 'THAI', '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE"]', '["Prawns", "Lemongrass", "Mushroom", "Lime leaves", "Chili", "Fish sauce"]', 12.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["18:30:00"]', 4.2, 1),
    ('Mango Sticky Rice', 'Sweet coconut sticky rice with fresh mango slices.', '/images/mealListingImages/mangoStickyRice.jpg', 'THAI', '["GLUTENFREE", "EGGFREE", "NUTFREE", "DAIRYFREE", "LACTOSEFREE", "SOYFREE"]', '["Glutinous rice", "Coconut milk", "Mango", "Sugar"]', 9.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["12:00:00", "17:00:00"]', 4.9, 1),
    ('Pho Bo', 'Vietnamese beef noodle soup with fresh herbs and bean sprouts.', '/images/mealListingImages/phoBo.jpg', 'VIETNAMESE', '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE", "GLUTENFREE"]', '["Rice noodles", "Beef", "Beef broth", "Bean sprouts", "Basil", "Lime"]', 14.00, 2, TRUE, '100 Swanston St', 'Melbourne', 'VIC', 3000, CURRENT_DATE() + 1, '["19:00:00"]', 4.7, 2),
    ('Banh Mi', 'Vietnamese baguette with grilled pork, pickled vegetables and coriander.', '/images/mealListingImages/banhMi.jpg', 'VIETNAMESE', '["DAIRYFREE", "LACTOSEFREE", "NUTFREE"]', '["Baguette", "Pork", "Carrot", "Daikon", "Coriander"]', 10.50, 1, TRUE, '100 Swanston St', 'Melbourne', 'VIC', 3000, CURRENT_DATE() + 1, '["12:15:00", "12:45:00"]', 4.8, 2),
    ('Vietnamese Spring Rolls', 'Fresh rice paper rolls with prawn, vermicelli and herbs, served with a peanut dipping sauce.', '/images/mealListingImages/vietnameseSpringRolls.jpg', 'VIETNAMESE', '["GLUTENFREE", "DAIRYFREE", "LACTOSEFREE", "EGGFREE"]', '["Rice paper", "Prawn", "Vermicelli noodles", "Lettuce", "Mint", "Peanut sauce"]', 11.00, 3, TRUE, '100 Swanston St', 'Melbourne', 'VIC', 3000, CURRENT_DATE() + 2, '["17:30:00"]', 4.5, 2),
    ('Bun Cha', 'Grilled pork patties with rice vermicelli, herbs and dipping sauce.', '/images/mealListingImages/bunCha.jpg', 'VIETNAMESE', '["DAIRYFREE", "LACTOSEFREE", "EGGFREE", "NUTFREE"]', '["Pork mince", "Rice vermicelli", "Lettuce", "Herbs", "Fish sauce"]', 14.50, 2, TRUE, '100 Swanston St', 'Melbourne', 'VIC', 3000, CURRENT_DATE() + 3, '["18:00:00", "18:30:00"]', 4.3, 1),
    ('Vietnamese Iced Coffee Flan', 'Silky egg custard flan topped with coffee and sugar.', '/images/mealListingImages/vietnameseIcedCoffeeFlan.jpg', 'VIETNAMESE', '["GLUTENFREE", "NUTFREE", "SOYFREE"]', '["Eggs", "Milk", "Coffee", "Sugar"]', 8.00, 4, TRUE, '100 Swanston St', 'Melbourne', 'VIC', 3000, CURRENT_DATE() + 3, '["13:00:00"]', 4.9, 2);
-- =====================================================
-- DUMMY ORDERS
-- =====================================================

INSERT INTO Orders
(id, orderStatus, cookStatus, quantity, pickupDate, pickupTime,
 timePlaced, total, completedAt, mealID, buyerID)
VALUES
    -- Jack orders 2 Chicken Adobo
    (1001, 'accepted',    'preparing', 2,
     '2026-09-18', '12:30:00', '10:15:00',
     29.00, NULL, 1, 2),

    -- Sylvia orders 1 Pork Sinigang
    (1002, 'accepted',    'ready', 1,
     '2026-09-18', '13:00:00', '10:30:00',
     15.00, NULL, 2, 3),

    -- Jack previously ordered 3 Pancit Bihon
    (1003, 'accepted',    'pickedUp', 3,
     '2026-09-17', '18:30:00', '16:45:00',
     39.00, '2026-09-17 18:35:00', 3, 2),

    -- Sylvia has a pending Lumpia order
    (1004, 'unconfirmed', 'newOrder', 1,
     '2026-09-19', '17:00:00', '09:20:00',
     10.00, NULL, 4, 3),

    -- Jack had a Beef Kare-Kare order rejected
    (1005, 'rejected',    'cancelled', 2,
     '2026-09-18', '19:00:00', '11:10:00',
     35.00, NULL, 5, 2),

    -- Sylvia orders Lumpia + Chicken Adobo
    (1006, 'accepted',    'preparing', 4,
     '2026-09-18', '17:30:00', '12:05:00',
     49.00, NULL, 4, 3),

    -- Jack orders 2 Sisig
    (1007, 'accepted',    'ready', 2,
     '2026-09-18', '19:30:00', '11:45:00',
     32.00, NULL, 6, 2),

    -- Sylvia places an unconfirmed Pad Thai + Mango Sticky Rice order
    (1008, 'unconfirmed', 'newOrder', 3,
     '2026-09-20', '12:00:00', '12:10:00',
     36.00, NULL, 7, 3),

    -- Jack previously picked up Pork Sinigang + Lumpia
    (1009, 'accepted',    'pickedUp', 2,
     '2026-09-16', '19:30:00', '17:00:00',
     25.00, '2026-09-16 19:42:00', 2, 2),

    -- Sylvia orders Pancit Bihon + Beef Kare-Kare
    (1010, 'accepted',    'preparing', 3,
     '2026-09-18', '18:00:00', '13:20:00',
     43.50, NULL, 3, 3),

    (1011, 'accepted',    'preparing', 2,
     '2026-12-30', '19:30:00', '17:00:00',
     25.00, '2026-09-16 19:42:00', 2, 2),

    (1012, 'accepted',    'preparing', 2,
     '2026-12-30', '19:30:00', '17:00:00',
     25.00, '2026-09-16 19:42:00', 2, 3),

    (1013, 'unconfirmed',    'newOrder', 2,
    '2026-12-30', '19:30:00', '17:00:00',
    32.00, NULL, 6, 2),

    (1014, 'unconfirmed',    'newOrder', 2,
    '2026-12-30', '19:30:00', '17:00:00',
    32.00, NULL, 6, 3);


-- =====================================================
-- DUMMY ORDER ITEMS
-- =====================================================

INSERT INTO OrderItems
(orderID, listingID, itemName, quantity, unitPrice, prepared)
VALUES

    -- =================================================
    -- Order 1001
    -- 2 x Chicken Adobo @ $14.50 = $29.00
    -- =================================================
    (1001, 1, 'Chicken Adobo', 2, 14.50, FALSE),

    -- =================================================
    -- Order 1002
    -- 1 x Pork Sinigang @ $15.00 = $15.00
    -- =================================================
    (1002, 2, 'Pork Sinigang', 1, 15.00, TRUE),

    -- =================================================
    -- Order 1003
    -- 3 x Pancit Bihon @ $13.00 = $39.00
    -- =================================================
    (1003, 3, 'Pancit Bihon', 3, 13.00, TRUE),

    -- =================================================
    -- Order 1004
    -- 1 x Lumpia Shanghai @ $10.00 = $10.00
    -- =================================================
    (1004, 4, 'Lumpia Shanghai', 1, 10.00, FALSE),

    -- =================================================
    -- Order 1005
    -- 2 x Beef Kare-Kare @ $17.50 = $35.00
    -- =================================================
    (1005, 5, 'Beef Kare-Kare', 2, 17.50, FALSE),

    -- =================================================
    -- Order 1006
    -- 2 x Lumpia Shanghai @ $10.00 = $20.00
    -- 2 x Chicken Adobo @ $14.50 = $29.00
    -- Total = $49.00
    -- =================================================
    (1006, 4, 'Lumpia Shanghai', 2, 10.00, TRUE),
    (1006, 1, 'Chicken Adobo', 2, 14.50, FALSE),

    -- =================================================
    -- Order 1007
    -- 2 x Sisig @ $16.00 = $32.00
    -- =================================================
    (1007, 6, 'Sisig', 2, 16.00, TRUE),

    -- =================================================
    -- Order 1008
    -- 2 x Pad Thai @ $13.50 = $27.00
    -- 1 x Mango Sticky Rice @ $9.00 = $9.00
    -- Total = $36.00
    -- =================================================
    (1008, 7, 'Pad Thai', 2, 13.50, FALSE),
    (1008, 10, 'Mango Sticky Rice', 1, 9.00, FALSE),

    -- =================================================
    -- Order 1009
    -- 1 x Pork Sinigang @ $15.00
    -- 1 x Lumpia Shanghai @ $10.00
    -- Total = $25.00
    -- =================================================
    (1009, 2, 'Pork Sinigang', 1, 15.00, TRUE),
    (1009, 4, 'Lumpia Shanghai', 1, 10.00, TRUE),

    -- =================================================
    -- Order 1010
    -- 2 x Pancit Bihon @ $13.00 = $26.00
    -- 1 x Beef Kare-Kare @ $17.50 = $17.50
    -- Total = $43.50
    -- =================================================
    (1010, 3, 'Pancit Bihon', 2, 13.00, TRUE),
    (1010, 5, 'Beef Kare-Kare', 1, 17.50, FALSE);

-- reviews data
INSERT INTO Reviews (rating, review, datePosted, orderItemID, buyerID) VALUES
   (5, 'Absolutely delicious! The chicken was tender and full of flavour.', '2026-09-12', 1, 2),
   (4, 'Really tasty and comforting. The portion was generous too.', '2026-09-13', 2, 3),
   (3, 'Good overall, although I thought it could have used a little more flavour.', '2026-09-14', 3, 2),
   (2, 'The lumpia was a bit greasy and not as crispy as I expected.', '2026-09-15', 4, 3),
   (1, 'Unfortunately, this was not enjoyable. The food was quite cold when I received it.', '2026-09-15', 5, 2),
   (5, 'Fantastic lumpia! Crispy, flavourful, and tasted freshly made.', '2026-09-16', 6, 3),
   (4, 'The adobo was very good. I would happily order it again.', '2026-09-16', 7, 3),
   (5, 'One of my favourite meals so far. Really rich and satisfying.', '2026-09-17', 8, 2),
   (3, 'Nice pad thai, but the noodles were slightly too soft for my preference.', '2026-09-17', 9, 3),
   (4, 'Sweet and enjoyable dessert. The mango flavour was especially nice.', '2026-09-18', 10, 3),
   (2, 'The flavour was okay, but the portion was smaller than I expected.', '2026-09-18', 11, 2),
   (5, 'Excellent lumpia. Crispy outside and really tasty filling.', '2026-09-19', 12, 2),
   (4, 'The pancit was delicious and had a good balance of vegetables and noodles.', '2026-09-19', 13, 3);